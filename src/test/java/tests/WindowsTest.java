package tests;

import pages.WindowsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WindowsTest extends BaseTest {

    @Test(description = "Open new tab and verify its content")
    public void testNewTab() {
        WindowsPage page = new WindowsPage(driver);
        page.open();
        page.clickNewTab();
        page.switchToNewWindow();

        String heading = page.getNewPageHeading();
        Assert.assertEquals(heading, "This is a sample page");

        page.closeCurrentWindowAndSwitch();
        Assert.assertTrue(driver.getCurrentUrl().contains("browser-windows"));
        System.out.println("PASSED: New tab opened and verified");
    }

    @Test(description = "Open new window and switch back")
    public void testNewWindow() {
        WindowsPage page = new WindowsPage(driver);
        page.open();
        page.clickNewWindow();
        page.switchToNewWindow();

        Assert.assertTrue(driver.getTitle().length() > 0,
            "New window should have a title");

        page.closeCurrentWindowAndSwitch();
        System.out.println("PASSED: New window handled");
    }
}
