package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class WebTablePage extends BasePage {

    @FindBy(id = "addNewRecordButton")
    private WebElement addButton;

    @FindBy(id = "searchBox")
    private WebElement searchBox;

    // Form fields inside the registration popup
    @FindBy(id = "firstName")
    private WebElement firstNameField;

    @FindBy(id = "lastName")
    private WebElement lastNameField;

    @FindBy(id = "userEmail")
    private WebElement emailField;

    @FindBy(id = "age")
    private WebElement ageField;

    @FindBy(id = "salary")
    private WebElement salaryField;

    @FindBy(id = "department")
    private WebElement deptField;

    @FindBy(id = "submit")
    private WebElement submitBtn;

    @FindBy(css = "span[title='Delete']")
    private List<WebElement> deleteButtons;

    public WebTablePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://demoqa.com/webtables");
    }

    public void clickAdd() {
        click(addButton);
    }

    public void fillForm(String firstName, String lastName,
                         String email, String age,
                         String salary, String dept) {
        type(firstNameField, firstName);
        type(lastNameField, lastName);
        type(emailField, email);
        type(ageField, age);
        type(salaryField, salary);
        type(deptField, dept);
    }

    public void submitForm() {
        click(submitBtn);
    }

    public void search(String keyword) {
        type(searchBox, keyword);
    }

    // Count only rows that have actual data (not empty placeholder rows)
    public int getNonEmptyRowCount() {
        List<WebElement> cells = driver.findElements(
            By.cssSelector(".rt-tbody .rt-tr-group .rt-td:first-child")
        );
        return (int) cells.stream()
                .filter(c -> !c.getText().trim().isEmpty())
                .count();
    }

    // Check if a specific name appears anywhere in the table
    public boolean isNameInTable(String name) {
        List<WebElement> cells = driver.findElements(
            By.cssSelector(".rt-tbody .rt-td")
        );
        return cells.stream()
                .anyMatch(c -> c.getText().trim().equals(name));
    }

    public void deleteFirstRecord() {
        if (!deleteButtons.isEmpty()) {
            jsClick(deleteButtons.get(0));
        }
    }
}
