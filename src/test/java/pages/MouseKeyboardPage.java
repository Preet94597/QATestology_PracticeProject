package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import utils.configReader;

// Page object for the "mouse and keyboard" practice page.
// It holds the locators and the actions we can do on this page.
public class MouseKeyboardPage {

    WebDriver driver;
    Actions actions;

    // Locators - hover
    By hoverTarget = By.cssSelector("div[data-testid='hover-target']");

    // Locators - single and double click
    By doubleClickButton = By.cssSelector("button[data-testid='dblclick-target']");
    By singleClickCount = By.cssSelector("span[data-testid='dblclick-single-count']");
    By doubleClickCount = By.cssSelector("span[data-testid='dblclick-double-count']");

    // Locators - right click
    By rightClickTarget = By.cssSelector("div[data-testid='rightclick-target']");
    By rightClickMenu = By.cssSelector("div[data-testid='rightclick-menu']");

    // Locators - drag and drop
    By designCard = By.cssSelector("div[data-testid='drag-item-Design']");
    By doneColumn = By.cssSelector("div[data-testid='drag-col-done']");

    // Locators - keyboard and scroll
    By keyboardTarget = By.cssSelector("div[data-testid='keyboard-target']");
    By scrollButton = By.cssSelector("button[data-testid='scroll-btn']");

    // Constructor
    public MouseKeyboardPage(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
    }

    public void open() {
        driver.get(configReader.get("base.url") + configReader.get("mouse.keyboard.page"));
    }

    // Hover
    public void hoverOnTarget() {
        actions.moveToElement(driver.findElement(hoverTarget)).perform();
    }

    public String getHoverTargetText() {
        return driver.findElement(hoverTarget).getText();
    }

    // Single and double click
    public void clickOnce() {
        driver.findElement(doubleClickButton).click();
    }

    public void doubleClick() {
        actions.doubleClick(driver.findElement(doubleClickButton)).perform();
    }

    public String getSingleClickCount() {
        return driver.findElement(singleClickCount).getText();
    }

    public String getDoubleClickCount() {
        return driver.findElement(doubleClickCount).getText();
    }

    // Right click
    public void rightClickOnTarget() {
        actions.contextClick(driver.findElement(rightClickTarget)).perform();
    }

    public boolean isRightClickMenuShown() {
        return driver.findElement(rightClickMenu).isDisplayed();
    }

    // Drag and drop
    public void dragDesignCardToDone() {
        WebElement source = driver.findElement(designCard);
        WebElement destination = driver.findElement(doneColumn);
        actions.clickAndHold(source).moveToElement(destination).release().perform();
    }

    public String getDoneColumnText() {
        return driver.findElement(doneColumn).getText();
    }

    // Keyboard
    public void scrollToKeyboardTarget() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", driver.findElement(keyboardTarget));
    }

    public void pressControlShiftK() {
        actions.click(driver.findElement(keyboardTarget))
                .keyDown(Keys.CONTROL)
                .keyDown(Keys.SHIFT)
                .sendKeys("k")
                .keyUp(Keys.SHIFT)
                .keyUp(Keys.CONTROL)
                .perform();
    }

    public String getKeyboardTargetText() {
        return driver.findElement(keyboardTarget).getText();
    }

    // Scroll
    public void clickScrollButton() {
        driver.findElement(scrollButton).click();
    }
}
