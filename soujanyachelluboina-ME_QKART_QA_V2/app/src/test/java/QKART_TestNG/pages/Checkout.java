package QKART_TESTNG.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Checkout {
    RemoteWebDriver driver;
    String url = "https://qkart-qa-web.labs.crio.do/checkout";
    private String addressToSelect;

    public Checkout(RemoteWebDriver driver) {
        this.driver = driver;
    }

    public void navigateToCheckout() {
        if (!this.driver.getCurrentUrl().equals(this.url)) {
            this.driver.get(this.url);
        }
    }

    /*
     * Return Boolean denoting the status of adding a new address
     */
    public Boolean addNewAddress(String addresString) {
        try {
            /*
             * Click on the "Add new address" button, enter the addressString in the address text
             * box and click on the "ADD" button to save the address
             */
            WebElement addNewAddress = driver.findElement(By.id("add-new-btn"));
            addNewAddress.click();
            WebElement addressArea = driver.findElement(
                    By.xpath("//textarea[@placeholder ='Enter your complete address']"));
            addressArea.sendKeys(addresString);

            WebElement addButton = driver.findElement(By.xpath("//button[text() ='Add']"));
            addButton.click();
            // Thread.sleep(2000);
            WebDriverWait wait = new WebDriverWait(driver, 2);
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
                    "//div[@class ='address-item not-selected MuiBox-root css-0']/div[1]/p")));



            return false;
        } catch (Exception e) {

            System.out.println("Exception occurred while entering address: " + e.getMessage());
            return false;
        }

    }


    /*
     * Return Boolean denoting the status of selecting an available address
     */
    public Boolean selectAddress(String addressToSelect) {
        this.addressToSelect = addressToSelect;
        try {
            /*
             * Iterate through all the address boxes to find the address box with matching text,
             * addressToSelect and click on it
             */
            List<WebElement> addressElements = driver.findElements(By.xpath(
                    "//div[@class ='address-item not-selected MuiBox-root css-0']/div[1]/p"));
            for (WebElement addressElement : addressElements) {
                String text = addressElement.getText();
                if (text.equals(addressToSelect)) {
                    addressElement.click();
                    return true;
                }
            }

            System.out.println("Unable to find the given address");
            return false;
        } catch (Exception e) {
            System.out.println(
                    "Exception Occurred while selecting the given address: " + e.getMessage());
            return false;
        }

    }

    /*
     * Return Boolean denoting the status of place order action
     */
    // TODO: CRIO_TASK_MODULE_XPATH - M1_2 Update locators to use Xpath
    public Boolean placeOrder() {
        try {
            // TODO: CRIO_TASK_MODULE_TEST_AUTOMATION - TEST CASE 05: MILESTONE 4
            // Find the "PLACE ORDER" button and click on it
            WebElement placeOrderButton =
                    driver.findElement(By.xpath("//button[text() ='PLACE ORDER']"));
            placeOrderButton.click();
            return false;

        } catch (Exception e) {
            System.out.println("Exception while clicking on PLACE ORDER: " + e.getMessage());
            return false;
        }
    }

    /*
     * Return Boolean denoting if the insufficient balance message is displayed
     */
    public Boolean verifyInsufficientBalanceMessage() {
        try {
            WebElement alertMessage = driver.findElement(By.id("notistack-snackbar"));
            if (alertMessage.isDisplayed()) {
                if (alertMessage.getText().equals(
                        "You do not have enough balance in your wallet for this purchase")) {
                    return true;
                } else {

                    return false;
                }
            }

        } catch (Exception e) {
            System.out.println(
                    "Exception while verifying insufficient balance message: " + e.getMessage());
            return false;
        }
        return null;
    }

}


