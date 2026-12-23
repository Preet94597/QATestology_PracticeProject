package practice;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.FormsPage;

// Tests only describe the steps. The page class does the real work.
public class Form_Interaction {

    WebDriver driver;
    FormsPage formsPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        formsPage = new FormsPage(driver);
        formsPage.open();
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void textArea() {
        formsPage.typeInTextArea("This is a sample text");
        Assert.assertEquals(formsPage.getTextAreaValue(), "This is a sample text");
    }

    @Test
    public void datePicker() {
        formsPage.typeDate("11112026");
        Assert.assertEquals(formsPage.getDateValue(), "2026-11-11");
    }

    @Test
    public void fileUpload() {
        // The file lives in the project, so the test works on any computer
        File file = new File("src/test/resources/upload-sample.txt");
        formsPage.uploadFile(file.getAbsolutePath());
        Assert.assertEquals(formsPage.getUploadedFileNameText(), "name: upload-sample.txt");
    }

    @Test
    public void slider() {
        String before = formsPage.getConfidenceSliderValue();
        formsPage.moveConfidenceSliderRight(5);
        formsPage.moveRangeMinSliderLeft(5);
        formsPage.moveRangeMaxSliderRight(5);
        Assert.assertNotEquals(formsPage.getConfidenceSliderValue(), before);
    }

    @Test
    public void autocomplete() {
        formsPage.typeInAutocomplete("Indi");
        formsPage.clickFirstSuggestion();
    }

    @Test
    public void formValidation() {
        formsPage.typeWebsite("w");
        formsPage.clickSubmit();

        Assert.assertEquals(formsPage.getNameError(), "Name is required");
        Assert.assertEquals(formsPage.getEmailError(), "Email is required");
        Assert.assertEquals(formsPage.getWebsiteError(), "Must start with http(s)://");
        Assert.assertEquals(formsPage.getPasswordError(), "Password must be at least 8 characters");
    }
}
