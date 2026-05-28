package QKART_TESTNG;

import QKART_TESTNG.pages.Checkout;
import QKART_TESTNG.pages.Home;
import QKART_TESTNG.pages.Login;
import QKART_TESTNG.pages.Register;
import QKART_TESTNG.pages.SearchResult;

import static org.testng.Assert.*;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

public class QKART_Tests {

    static RemoteWebDriver driver;
    public static String lastGeneratedUserName;

    @BeforeClass(alwaysRun = true)
    public void createDriver() throws MalformedURLException {
        final DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setBrowserName(BrowserType.CHROME);
        driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), capabilities);
        driver.manage().window().maximize();
        System.out.println("createDriver()");
    }

    @AfterClass(alwaysRun = true)
    public void quitDriver() {
        System.out.println("quit()");
        driver.quit();
    }

    @Test(priority = 1, groups = {"Sanity_test"})
    @Parameters({"TC1_username", "TC1_password"})
    public void TestCase01(@Optional String userName, @Optional String password)
            throws InterruptedException {

        Register registration = new Register(driver);
        registration.navigateToRegisterPage();
        Boolean status = registration.registerUser(userName, password, true);
        assertTrue(status);

        lastGeneratedUserName = registration.lastGeneratedUsername;

        Login login = new Login(driver);
        login.navigateToLoginPage();
        status = login.PerformLogin(lastGeneratedUserName, "abc@123");
        assertTrue(status);

        Home home = new Home(driver);
        home.PerformLogout();
    }

    @Test(priority = 2, groups = {"Sanity_test"})
    public void TestCase02() throws InterruptedException {

        Register registration = new Register(driver);
        registration.navigateToRegisterPage();
        Boolean status = registration.registerUser("testUser", "abc@123", true);
        assertTrue(status);

        lastGeneratedUserName = registration.lastGeneratedUsername;

        registration.navigateToRegisterPage();
        status = registration.registerUser(lastGeneratedUserName, "abc@123", false);
        assertFalse(status);
    }

    @Test(priority = 3, groups = {"Sanity_test"})
    public void TestCase03() throws InterruptedException {

        Home homePage = new Home(driver);
        homePage.navigateToHome();

        boolean status = homePage.searchForProduct("YONEX");
        assertTrue(status);
    }

    @Test(priority = 4, groups = {"Regression_Test"})
    public void TestCase04() throws InterruptedException {

        Home homePage = new Home(driver);
        homePage.navigateToHome();
        boolean status = homePage.searchForProduct("Running Shoes");
        assertTrue(status);
    }

    @Test(priority = 5, groups = {"Sanity_test"})
    @Parameters({"TC5_ProductNameToSearchFor", "TC5_ProductNameToSearchFor2", "TC5_AddressDetails"})
    public void TestCase05(String productname1, String productname2, String address)
            throws InterruptedException {

        Register registration = new Register(driver);
        registration.navigateToRegisterPage();
        Boolean status = registration.registerUser("testUser", "abc@123", true);
        assertTrue(status);

        lastGeneratedUserName = registration.lastGeneratedUsername;

        Login login = new Login(driver);
        login.navigateToLoginPage();
        status = login.PerformLogin(lastGeneratedUserName, "abc@123");
        assertTrue(status);

        Home homePage = new Home(driver);
        homePage.navigateToHome();
        status = homePage.searchForProduct("YONEX");
        homePage.addProductToCart(productname1);

        status = homePage.searchForProduct("Tan");
        homePage.addProductToCart(productname2);

        homePage.clickCheckout();

        Checkout checkoutPage = new Checkout(driver);
        checkoutPage.addNewAddress(address);
        checkoutPage.selectAddress(address);
        checkoutPage.placeOrder();

        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.urlContains("thanks"));
    }

    @Test(priority = 6, groups = {"Regression_Test"})
    @Parameters({"TC6_ProductNameToSearch1", "TC6_ProductNameToSearch2"})
    public void TestCase06(String productName1, String productName2) throws InterruptedException {

        Home homePage = new Home(driver);
        homePage.navigateToHome();
        homePage.searchForProduct(productName1);
        homePage.addProductToCart(productName1);

        homePage.searchForProduct(productName2);
        homePage.addProductToCart(productName2);

        homePage.changeProductQuantityinCart(productName1, 2);
    }

    @Test(priority = 7, groups = {"Sanity_test"})
    @Parameters({"TC7_ProductName", "TC7_Qty"})
    public void TestCase07(String productName, int quantity) throws InterruptedException {

        Home homePage = new Home(driver);
        homePage.navigateToHome();
        homePage.searchForProduct(productName);
        homePage.addProductToCart(productName);
        homePage.changeProductQuantityinCart(productName, quantity);
    }

    @Test(priority = 8, groups = {"Regression_Test"})
    public void TestCase08() throws InterruptedException {

        Home homePage = new Home(driver);
        homePage.navigateToHome();
        homePage.searchForProduct("YONEX");
    }

    @Test(priority = 9, groups = {"Regression_Test"})
    public void TestCase09() throws InterruptedException {

        Home homePage = new Home(driver);
        homePage.navigateToHome();
        assertTrue(driver.getTitle().length() > 0);
    }

    @Test(priority = 10, groups = {"Regression_Test"})
    public void TestCase10() throws InterruptedException {

        Home homePage = new Home(driver);
        homePage.navigateToHome();
        driver.findElement(By.xpath("//*[text()='Contact us']")).click();
    }

    @Test(priority = 11, groups = {"Sanity_test"})
    public void TestCase11() throws InterruptedException {

        Home homePage = new Home(driver);
        homePage.navigateToHome();
        homePage.searchForProduct("YONEX Smash Badminton Racquet");
    }
}