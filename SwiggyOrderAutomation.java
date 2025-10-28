import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SwiggyOrderAutomation {

    public static void main(String[] args) throws InterruptedException {

        // Setup WebDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // Open Swiggy home page
            driver.get("https://www.swiggy.com/");
            System.out.println("Page Title: " + driver.getTitle());
            System.out.println("Page URL: " + driver.getCurrentUrl());

            // Wait for manual popups or login actions
            Thread.sleep(40000);  // Adjusted for realistic interaction

            // Enter delivery location
            WebElement locationInput = driver.findElement(By.id("location"));
            locationInput.sendKeys("Prakashnagar, Payakapuram, Vijayawada, Andhra Pradesh 520015, India");
            Thread.sleep(2000);
            locationInput.sendKeys(Keys.ENTER);
            System.out.println("✅ Delivery location selected.");

            // Navigate to search page
            driver.get("https://www.swiggy.com/search");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // Search for Domino's Pizza
            WebElement searchBar = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("input[placeholder='Search for restaurants and food']")));
            searchBar.sendKeys("Domino's Pizza");
            Thread.sleep(2000);

            // Click first suggestion
            WebElement firstSuggestion = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("button[data-testid='autosuggest-item']")));
            firstSuggestion.click();
            Thread.sleep(3000);

            // Click Domino's restaurant card
            WebElement restaurantCard = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("div[data-testid='resturant-card-name']")));
            restaurantCard.click();
            Thread.sleep(4000);

            // Print restaurant name
            try {
                WebElement restaurantName = driver.findElement(By.xpath("//h1[contains(@class,'restaurant-name')]"));
                System.out.println("🏪 Selected Restaurant: " + restaurantName.getText());
            } catch (Exception e) {
                System.out.println("⚠️ Restaurant name not found.");
            }

            // Close "Got it!" popup if present
            clickIfPresent(driver, wait, "//button[.//span[text()='Got it!']]", "Popup closed successfully!");

            // Open MENU
            clickIfPresent(driver, wait, "//*[@id='browse-menu-btn']", "MENU button clicked.");

            // Open PIZZA MANIA section
            clickIfPresent(driver, wait, "//div[@data-testid='nav-cid-PIZZA_MANIA']", "PIZZA MANIA section clicked.");

            // Add first pizza
            clickIfPresent(driver, wait, "//button[contains(@class,'add-button-center-container')]", "Pizza added to cart.");

            // Click Continue on customization popup
            clickIfPresent(driver, wait, "//button[@data-testid='menu-customize-continue-button' and span[text()='Continue']]", "Continue button clicked.");

            // Click Add Item to cart
            clickIfPresent(driver, wait, "//button[@data-cy='customize-footer-add-button' and span[text()='Add Item to cart']]", "Item added to cart.");

            // Go to checkout
            driver.get("https://www.swiggy.com/checkout");

            // Increase item quantity
            clickIfPresent(driver, wait, "//div[contains(@class,'x3I9r')]//div[text()='+']", "Quantity increased.");

            // Click REPEAT LAST button
            clickIfPresent(driver, wait, "//button[text()='REPEAT LAST']", "'REPEAT LAST' clicked.");

            // Click Deliver Here
            clickIfPresent(driver, wait, "//div[text()='Deliver Here']", "'Deliver Here' clicked.");

            // Click Proceed to Pay
            clickIfPresent(driver, wait, "//button[text()='Proceed to Pay']", "'Proceed to Pay' clicked.");

        } finally {
            // Close browser
            driver.quit();
            System.out.println("🚗 Browser closed successfully.");
        }
    }

    /**
     * Utility method to click an element if present using JavaScript for reliability.
     */
    private static void clickIfPresent(WebDriver driver, WebDriverWait wait, String xpath, String successMessage) {
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
            System.out.println("✅ " + successMessage);
            Thread.sleep(1000);
        } catch (Exception e) {
            System.out.println("⚠️ Could not perform action: " + successMessage);
        }
    }
}
