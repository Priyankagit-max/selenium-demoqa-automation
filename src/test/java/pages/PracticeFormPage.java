package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PracticeFormPage extends BasePage {

    @FindBy(id = "firstName")
    private WebElement firstNameInput;

    @FindBy(id = "lastName")
    private WebElement lastNameInput;

    @FindBy(id = "userEmail")
    private WebElement emailInput;

    @FindBy(id = "userNumber")
    private WebElement mobileInput;

    @FindBy(id = "currentAddress")
    private WebElement addressInput;

    @FindBy(id = "submit")
    private WebElement submitBtn;

    // Confirmation modal title
    @FindBy(id = "example-modal-sizes-title-lg")
    private WebElement modalTitle;

    @FindBy(css = "button.close")
    private WebElement closeModalBtn;

    public PracticeFormPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://demoqa.com/automation-practice-form");
    }

    public void enterFirstName(String name) {
        type(firstNameInput, name);
    }

    public void enterLastName(String name) {
        type(lastNameInput, name);
    }

    public void enterEmail(String email) {
        type(emailInput, email);
    }

    public void enterMobile(String mobile) {
        type(mobileInput, mobile);
    }

    public void selectGender(String gender) {
        // Click the label because radio inputs are hidden on demoqa
        driver.findElement(By.xpath("//label[text()='" + gender + "']")).click();
    }

    public void enterAddress(String address) {
        type(addressInput, address);
    }

    public void submit() {
        jsClick(submitBtn);
    }

    public boolean isModalVisible() {
        return isVisible(modalTitle);
    }

    public String getModalTitle() {
        return getText(modalTitle);
    }

    public void closeModal() {
        click(closeModalBtn);
    }
}
