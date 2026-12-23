package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.configReader;

// Page object for the "complex components" practice page.
// It holds the locators and the actions we can do on this page.
public class ComplexPage {

	WebDriver driver;
	WebDriverWait wait;

	// Locators
	By overviewTab = By.cssSelector("button[data-testid='tab-overview']");
	By detailsTab = By.cssSelector("button[data-testid='tab-details']");
	By settingsTab = By.cssSelector("button[data-testid='tab-settings']");

	By firstQuestion = By.xpath("//button[normalize-space()='What is QaTestology?']");
	By secondQuestion = By.xpath("//button[normalize-space()='Why practise here?']");

	By modalOpenButton = By.cssSelector("button[data-testid='modal-open-btn']");
	By modalInput = By.cssSelector("input[placeholder='Type something']");
	By modalSaveButton = By.cssSelector("button[data-testid='modal-save-btn']");

	By tooltipButton = By.cssSelector("button[data-testid='tooltip-target']");
	By tooltipText = By.cssSelector("div[data-testid='tooltip-content']");

	// Constructor
	public ComplexPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	public void open() {
		driver.get(configReader.get("base.url") + configReader.get("complex.page"));
	}

	// Tabs
	public void clickOverviewTab() {
		driver.findElement(overviewTab).click();
	}

	public void clickDetailsTab() {
		driver.findElement(detailsTab).click();
	}

	public void clickSettingsTab() {
		driver.findElement(settingsTab).click();
	}

	public boolean isOverviewTabSelected() {
		return driver.findElement(overviewTab).getAttribute("aria-selected").equals("true");
	}

	public boolean isDetailsTabSelected() {
		return driver.findElement(detailsTab).getAttribute("aria-selected").equals("true");
	}

	public boolean isSettingsTabSelected() {
		return driver.findElement(settingsTab).getAttribute("aria-selected").equals("true");
	}

	// Accordion
	public void clickFirstQuestion() {
		wait.until(ExpectedConditions.elementToBeClickable(firstQuestion)).click();
	}

	public void clickSecondQuestion() {
		wait.until(ExpectedConditions.elementToBeClickable(secondQuestion)).click();
	}

	public boolean isFirstQuestionOpen() {
		return driver.findElement(firstQuestion).getAttribute("aria-expanded").equals("true");
	}

	public boolean isSecondQuestionOpen() {
		return driver.findElement(secondQuestion).getAttribute("aria-expanded").equals("true");
	}

	// Modal
	public void openModal() {
		driver.findElement(modalOpenButton).click();
	}

	public void typeInModal(String text) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(modalInput)).sendKeys(text);
	}

	public void saveModal() {
		driver.findElement(modalSaveButton).click();
	}

	// Tooltip
	public void hoverOnTooltipButton() {
		Actions actions = new Actions(driver);
		actions.moveToElement(driver.findElement(tooltipButton)).perform();
	}

	public String getTooltipText() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(tooltipText)).getText();
	}
}
