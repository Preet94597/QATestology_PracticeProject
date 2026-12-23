package practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.MouseKeyboardPage;

// Tests only describe the steps. The page class does the real work.
public class Pointer_Gestures_And_KeyboardEvents {

    WebDriver driver;
    MouseKeyboardPage mousePage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        mousePage = new MouseKeyboardPage(driver);
        mousePage.open();
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void hover() {
        mousePage.hoverOnTarget();
        System.out.println(mousePage.getHoverTargetText());
    }

    @Test
    public void doubleClick() {
        mousePage.clickOnce();
        System.out.println("Single clicks: " + mousePage.getSingleClickCount());

        mousePage.doubleClick();
        System.out.println("Double clicks: " + mousePage.getDoubleClickCount());
        Assert.assertEquals(mousePage.getDoubleClickCount(), "double: 1");
    }

    @Test
    public void rightClick() {
        mousePage.rightClickOnTarget();
        Assert.assertTrue(mousePage.isRightClickMenuShown());
    }

    @Test
    public void dragAndDrop() {
        mousePage.dragDesignCardToDone();
        System.out.println(mousePage.getDoneColumnText());
        Assert.assertTrue(mousePage.getDoneColumnText().contains("Design"));
    }

    @Test
    public void keybBoard() {
        mousePage.scrollToKeyboardTarget();
        mousePage.pressControlShiftK();
        System.out.println(mousePage.getKeyboardTargetText());
    }

    @Test
    public void scrolling() {
        mousePage.clickScrollButton();
    }
}
