package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import utils.configReader;

// Page object for the "basic" practice page.
// It holds the locators and the actions we can do on this page.
public class BasicPage {

    WebDriver driver;

    // Locators - text
    By heading = By.xpath("//h3[@data-testid='heading-h3']");
    By paragraph = By.xpath("//p[contains(text(),'This is a paragraph')]");

    // Locators - buttons and links
    By counterButton = By.xpath("//button[@data-testid='btn-counter']");
    By disableTargetButton = By.xpath("//button[contains(text(), 'Disable target')]");
    By disabledButton = By.xpath("//button[contains(text(),'disabled')]");
    By linkSection = By.xpath("//div[@data-testid='stage-link']");

    // Locators - inputs
    By nameInput = By.xpath("//input[@placeholder='Type your name']");
    By numberInput = By.cssSelector("input[data-testid='input-number']");
    By emailInput = By.cssSelector("input[type='email']");
    By passwordInput = By.cssSelector("input[type='password']");
    By readOnlyInput = By.cssSelector("input[value=\"you can't edit me\"]");

    // Locators - checkbox, radio, dropdown
    By checkboxes = By.xpath("//button[@role='checkbox']");
    By performanceRadio = By.xpath("//span[contains(text(),'performance')]");
    By colourDropdown = By.xpath("//select[@data-testid='select-colour']");

    // Constructor
    public BasicPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get(configReader.get("base.url") + configReader.get("basic.page"));
    }

    // Text
    public String getHeadingText() {
        return driver.findElement(heading).getText();
    }

    public String getParagraphText() {
        return driver.findElement(paragraph).getText();
    }

    // Buttons and links
    public void clickCounterButton() {
        driver.findElement(counterButton).click();
    }

    public void clickDisableTargetButton() {
        driver.findElement(disableTargetButton).click();
    }

    public String getDisabledButtonText() {
        return driver.findElement(disabledButton).getText();
    }

    public String getLinkSectionHref() {
        return driver.findElement(linkSection).getAttribute("href");
    }

    // Inputs
    public void typeName(String name) {
        driver.findElement(nameInput).sendKeys(name);
    }

    public void typeNumber(String number) {
        driver.findElement(numberInput).sendKeys(number);
    }

    public void typeEmail(String email) {
        driver.findElement(emailInput).clear();
        driver.findElement(emailInput).sendKeys(email);
    }

    public void typePassword(String password) {
        driver.findElement(passwordInput).clear();
        driver.findElement(passwordInput).sendKeys(password);
    }

    public String getReadOnlyValue() {
        return driver.findElement(readOnlyInput).getAttribute("value");
    }

    // Checkboxes
    public void tickAllCheckboxes() {
        List<WebElement> allCheckboxes = driver.findElements(checkboxes);
        for (int i = 0; i < allCheckboxes.size(); i++) {
            WebElement checkbox = allCheckboxes.get(i);
            if (!checkbox.getAttribute("aria-checked").equals("true")) {
                checkbox.click();
            }
        }
    }

    public boolean areAllCheckboxesTicked() {
        List<WebElement> allCheckboxes = driver.findElements(checkboxes);
        for (int i = 0; i < allCheckboxes.size(); i++) {
            if (!allCheckboxes.get(i).getAttribute("aria-checked").equals("true")) {
                return false;
            }
        }
        return true;
    }

    // Radio button
    public void clickPerformanceRadio() {
        driver.findElement(performanceRadio).click();
    }

    // Dropdown
    public void selectColourByText(String colour) {
        Select select = new Select(driver.findElement(colourDropdown));
        select.selectByVisibleText(colour);
    }

    public void selectColourByIndex(int index) {
        Select select = new Select(driver.findElement(colourDropdown));
        select.selectByIndex(index);
    }

    public String getSelectedColour() {
        Select select = new Select(driver.findElement(colourDropdown));
        return select.getFirstSelectedOption().getText();
    }
}
