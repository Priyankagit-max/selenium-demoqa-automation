package tests;

import pages.PracticeFormPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PracticeFormTest extends BaseTest {

    @Test(description = "Fill and submit practice form")
    public void testSubmitForm() {
        PracticeFormPage page = new PracticeFormPage(driver);
        page.open();

        page.enterFirstName("John");
        page.enterLastName("Doe");
        page.enterEmail("john@test.com");
        page.selectGender("Male");
        page.enterMobile("9876543210");
        page.enterAddress("123 Test Street, Hyderabad");
        page.submit();

        Assert.assertTrue(page.isModalVisible(),
            "Confirmation modal should appear after submit");
        Assert.assertEquals(page.getModalTitle(),
            "Thanks for submitting the form");

        page.closeModal();
        System.out.println("PASSED: Practice form submitted successfully");
    }
}
