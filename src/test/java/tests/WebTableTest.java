package tests;

import pages.WebTablePage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class WebTableTest extends BaseTest {

    // DataProvider: runs the test once for each row of data
    @DataProvider(name = "users")
    public Object[][] getUsers() {
        return new Object[][] {
            { "Alice", "Smith",  "alice@test.com", "28", "60000", "QA"  },
            { "Bob",   "Jones",  "bob@test.com",   "32", "70000", "Dev" }
        };
    }

    @Test(description = "Add new record to table",
          dataProvider = "users")
    public void testAddRecord(String firstName, String lastName,
                               String email, String age,
                               String salary, String dept) {
        WebTablePage page = new WebTablePage(driver);
        page.open();
        page.clickAdd();
        page.fillForm(firstName, lastName, email, age, salary, dept);
        page.submitForm();

        // Search and verify the record was added
        page.search(firstName);
        try { Thread.sleep(500); } catch (InterruptedException e) {}

        Assert.assertTrue(page.isNameInTable(firstName),
            firstName + " should appear in table after adding");
        System.out.println("PASSED: Record added for " + firstName);
    }

    @Test(description = "Search for existing record")
    public void testSearch() {
        WebTablePage page = new WebTablePage(driver);
        page.open();
        page.search("Cierra");

        try { Thread.sleep(500); } catch (InterruptedException e) {}

        Assert.assertTrue(page.getNonEmptyRowCount() > 0,
            "Cierra should be found in table");
        System.out.println("PASSED: Search found results");
    }

    @Test(description = "Delete a record from table")
    public void testDelete() {
        WebTablePage page = new WebTablePage(driver);
        page.open();

        int before = page.getNonEmptyRowCount();
        page.deleteFirstRecord();

        try { Thread.sleep(500); } catch (InterruptedException e) {}

        int after = page.getNonEmptyRowCount();
        Assert.assertTrue(after < before,
            "Row count should decrease after delete");
        System.out.println("PASSED: Record deleted. Before=" + before + " After=" + after);
    }
}
