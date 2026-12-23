package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.configReader;

// Page object for the "forms" practice page.
// It holds the locators and the actions we can do on this page.
public class FormsPage {

    WebDriver driver;
    WebDriverWait wait;

    // Locators - simple fields
    By textArea = By.xpath("//div[@data-testid='stage-textarea']/textarea");
    By dateInput = By.cssSelector("input[type='date']");
    By fileInput = By.cssSelector("input[type='file']");
    By uploadedFileName = By.xpath("//b[contains(text(),'name:')]/..");

    // Locators - sliders
    By confidenceSlider = By.cssSelector("span[role='slider']");
    By rangeMinSlider = By.cssSelector("span[role='slider'][aria-label='Minimum']");
    By rangeMaxSlider = By.cssSelector("span[role='slider'][aria-label='Maximum']");

    // Locators - autocomplete
    By autocompleteInput = By.cssSelector("input[data-testid='autocomplete-input']");
    By autocompleteSuggestions = By.cssSelector("div[data-testid='autocomplete-suggestions']");

    // Locators - validation form
    By submitButton = By.cssSelector("button[type='submit']");
    By websiteInput = By.cssSelector("input[data-testid='validate-website']");
    By nameError = By.cssSelector("div[data-testid='validate-name-error']");
    By emailError = By.cssSelector("div[data-testid='validate-email-error']");
    By websiteError = By.cssSelector("div[data-testid='validate-website-error']");
    By passwordError = By.cssSelector("div[data-testid='validate-pw-error']");

    // Constructor
    public FormsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(configReader.get("base.url") + configReader.get("forms.page"));
    }

    // Text area
    public void typeInTextArea(String text) {
        driver.findElement(textArea).clear();
        driver.findElement(textArea).sendKeys(text);
    }

    public String getTextAreaValue() {
        return driver.findElement(textArea).getAttribute("value");
    }

    // Date picker
    public void typeDate(String date) {
        driver.findElement(dateInput).sendKeys(date);
    }

    public String getDateValue() {
        return driver.findElement(dateInput).getAttribute("value");
    }

    // File upload
    public void uploadFile(String fullFilePath) {
        driver.findElement(fileInput).sendKeys(fullFilePath);
    }

    public String getUploadedFileNameText() {
        return driver.findElement(uploadedFileName).getText();
    }

    // Sliders
    public void moveConfidenceSliderRight(int steps) {
        for (int i = 0; i < steps; i++) {
            driver.findElement(confidenceSlider).sendKeys(Keys.ARROW_RIGHT);
        // [LINES 85-91 ARE MISSING BETWEEN SCREENSHOTS]
        // Likely closes moveConfidenceSliderRight() and defines moveRangeMinSliderLeft(int steps)
        }
    }

    public void moveRangeMaxSliderRight(int steps) {
        for (int i = 0; i < steps; i++) {
            driver.findElement(rangeMaxSlider).sendKeys(Keys.ARROW_RIGHT);
        }
    }
    
    public void moveRangeMinSliderLeft(int steps) {
        for (int i = 0; i < steps; i++) {
            driver.findElement(rangeMinSlider).sendKeys(Keys.ARROW_LEFT);
        }
    }
    

    public String getConfidenceSliderValue() {
        return driver.findElement(confidenceSlider).getAttribute("aria-valuenow");
    }

    // Autocomplete
    public void typeInAutocomplete(String text) {
        driver.findElement(autocompleteInput).sendKeys(text);
    }

    public void clickFirstSuggestion() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(autocompleteSuggestions)).click();
    }

    // Validation form
    public void clickSubmit() {
        driver.findElement(submitButton).click();
    }

    public void typeWebsite(String website) {
        driver.findElement(websiteInput).sendKeys(website);
    }

    public String getNameError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(nameError)).getText();
    }

    public String getEmailError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(emailError)).getText();
    }

    public String getWebsiteError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(websiteError)).getText();
    }

    public String getPasswordError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(passwordError)).getText();
    }
}
