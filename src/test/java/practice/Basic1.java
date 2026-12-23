package practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.BasicPage;
import utils.configReader;

// Tests only describe the steps. The page class does the real work.
public class Basic1 {

    WebDriver driver;
    BasicPage basicPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        basicPage = new BasicPage(driver);
        basicPage.open();
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void TxtLocate() {
        String text = basicPage.getHeadingText();
        System.out.println(text);
        Assert.assertFalse(text.isEmpty());
    }

    @Test
    public void ParagraphLocate() {
        String text = basicPage.getParagraphText();
        System.out.println(text);
        Assert.assertTrue(text.contains("This is a paragraph"));
    }

    @Test
    public void ButtonClick() {
        basicPage.clickCounterButton();
        basicPage.clickDisableTargetButton();
        Assert.assertEquals(basicPage.getDisabledButtonText(), "I am disabled");
    }

    @Test
    public void LinkClick() {
        String href = basicPage.getLinkSectionHref();
        System.out.println(href);
    }

    @Test
    public void input() {
        basicPage.typeName(configReader.get("user.name"));
        basicPage.typeNumber("20");
        basicPage.typeEmail(configReader.get("user.email"));
        basicPage.typePassword(configReader.get("user.password"));
        Assert.assertEquals(basicPage.getReadOnlyValue(), "you can't edit me");
    }

    @Test
    public void checkbox() {
        basicPage.tickAllCheckboxes();
        Assert.assertTrue(basicPage.areAllCheckboxesTicked());
    }

    @Test
    public void Radiobutton() {
        basicPage.clickPerformanceRadio();
    }

    @Test
    public void dropDown() {
        basicPage.selectColourByText("Green");
        Assert.assertEquals(basicPage.getSelectedColour(), "Green");

        basicPage.selectColourByIndex(3);
    }
}
