package practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.ComplexPage;

// Tests only describe the steps. The page class does the real work.
public class ComplexComponents {

    WebDriver driver;
    ComplexPage complexPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        complexPage = new ComplexPage(driver);
        complexPage.open();
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void tab() {
        complexPage.clickDetailsTab();
        Assert.assertTrue(complexPage.isDetailsTabSelected());

        complexPage.clickSettingsTab();
        Assert.assertTrue(complexPage.isSettingsTabSelected());

        complexPage.clickOverviewTab();
        Assert.assertTrue(complexPage.isOverviewTabSelected());
    }

    @Test
    public void accordion() {
        complexPage.clickFirstQuestion();
        Assert.assertTrue(complexPage.isFirstQuestionOpen());

        complexPage.clickSecondQuestion();
        Assert.assertTrue(complexPage.isSecondQuestionOpen());
    }

    @Test
    public void modalDialog() {
        complexPage.openModal();
        complexPage.typeInModal("hello");
        complexPage.saveModal();
    }

    @Test
    public void hoverTooltip() {
        complexPage.hoverOnTooltipButton();
        String message = complexPage.getTooltipText();
        System.out.println(message);
        Assert.assertFalse(message.isEmpty());
    }
}
