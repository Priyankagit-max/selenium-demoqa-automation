package tests;

import pages.TextBoxPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TextBoxTest extends BaseTest {

    @Test(description = "Fill text box form and verify output")
    public void testFillTextBox() {
        TextBoxPage page = new TextBoxPage(driver);
        page.open();

        page.enterFullName("John Doe");
        page.enterEmail("john@test.com");
        page.enterCurrentAddress("123 Main Street");
        page.enterPermanentAddress("456 Park Avenue");
        page.clickSubmit();

        Assert.assertTrue(page.getOutputName().contains("John Doe"),
            "Output name should contain John Doe");
        Assert.assertTrue(page.getOutputEmail().contains("john@test.com"),
            "Output email should contain john@test.com");

        System.out.println("PASSED: TextBox form submitted and verified");
    }
}
