package tests;

import pages.CheckBoxPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckBoxTest extends BaseTest {

    @Test(description = "Expand tree and select Home checkbox")
    public void testSelectHome() {
        CheckBoxPage page = new CheckBoxPage(driver);
        page.open();
        page.expandAll();

        // Small pause for expand animation to complete
        try { Thread.sleep(800); } catch (InterruptedException e) {}

        page.selectHomeCheckbox();

        Assert.assertTrue(page.getSelectedCount() > 0,
            "At least one item should be selected");
        System.out.println("PASSED: Selected items - " + page.getSelectedNames());
    }
}
