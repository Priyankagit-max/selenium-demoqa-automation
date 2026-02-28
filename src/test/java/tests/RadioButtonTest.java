package tests;

import pages.RadioButtonPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RadioButtonTest extends BaseTest {

    @Test(description = "Select Yes radio and verify message")
    public void testSelectYes() {
        RadioButtonPage page = new RadioButtonPage(driver);
        page.open();
        page.selectYes();

        Assert.assertEquals(page.getSuccessMessage(), "Yes");
        System.out.println("PASSED: Yes radio selected");
    }

    @Test(description = "Select Impressive radio and verify message")
    public void testSelectImpressive() {
        RadioButtonPage page = new RadioButtonPage(driver);
        page.open();
        page.selectImpressive();

        Assert.assertEquals(page.getSuccessMessage(), "Impressive");
        System.out.println("PASSED: Impressive radio selected");
    }

    @Test(description = "Verify No radio button is disabled")
    public void testNoRadioIsDisabled() {
        RadioButtonPage page = new RadioButtonPage(driver);
        page.open();

        Assert.assertTrue(page.isNoRadioDisabled(),
            "No radio should be disabled");
        System.out.println("PASSED: No radio is disabled");
    }
}
