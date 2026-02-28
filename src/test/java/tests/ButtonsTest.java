package tests;

import pages.ButtonsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ButtonsTest extends BaseTest {

    @Test(description = "Double click button and verify message")
    public void testDoubleClick() {
        ButtonsPage page = new ButtonsPage(driver);
        page.open();
        page.doDoubleClick();

        String msg = page.getDoubleClickMessage();
        Assert.assertEquals(msg, "You have done a double click");
        System.out.println("PASSED: " + msg);
    }

    @Test(description = "Right click button and verify message")
    public void testRightClick() {
        ButtonsPage page = new ButtonsPage(driver);
        page.open();
        page.doRightClick();

        String msg = page.getRightClickMessage();
        Assert.assertEquals(msg, "You have done a right click");
        System.out.println("PASSED: " + msg);
    }

    @Test(description = "Single click button and verify message")
    public void testSingleClick() {
        ButtonsPage page = new ButtonsPage(driver);
        page.open();
        page.doSingleClick();

        String msg = page.getSingleClickMessage();
        Assert.assertEquals(msg, "You have done a dynamic click");
        System.out.println("PASSED: " + msg);
    }
}
