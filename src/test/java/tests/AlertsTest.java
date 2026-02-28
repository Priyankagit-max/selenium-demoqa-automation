package tests;

import pages.AlertsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertsTest extends BaseTest {

    @Test(description = "Handle simple alert")
    public void testSimpleAlert() {
        AlertsPage page = new AlertsPage(driver);
        page.open();
        page.clickSimpleAlert();

        String text = page.getAlertText();
        Assert.assertTrue(text.contains("You clicked a button"),
            "Alert text mismatch: " + text);

        page.acceptAlert();
        System.out.println("PASSED: Simple alert handled");
    }

    @Test(description = "Accept confirm dialog")
    public void testAcceptConfirm() {
        AlertsPage page = new AlertsPage(driver);
        page.open();
        page.clickConfirmAlert();
        page.acceptAlert();

        Assert.assertEquals(page.getConfirmResult(), "You selected Ok");
        System.out.println("PASSED: Confirm accepted");
    }

    @Test(description = "Dismiss confirm dialog")
    public void testDismissConfirm() {
        AlertsPage page = new AlertsPage(driver);
        page.open();
        page.clickConfirmAlert();
        page.dismissAlert();

        Assert.assertEquals(page.getConfirmResult(), "You selected Cancel");
        System.out.println("PASSED: Confirm dismissed");
    }

    @Test(description = "Handle prompt alert with input")
    public void testPromptAlert() {
        AlertsPage page = new AlertsPage(driver);
        page.open();
        page.clickPromptAlert();
        page.typeInPromptAndAccept("Hello QA");

        Assert.assertTrue(page.getPromptResult().contains("Hello QA"),
            "Prompt result should contain Hello QA");
        System.out.println("PASSED: Prompt alert handled");
    }

    @Test(description = "Handle timer alert")
    public void testTimerAlert() {
        AlertsPage page = new AlertsPage(driver);
        page.open();
        page.clickTimerAlert();
        // Wait handles the 5 second delay automatically
        page.acceptAlert();
        System.out.println("PASSED: Timer alert handled");
    }
}
