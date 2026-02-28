package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TextBoxPage extends BasePage {

    // Input fields
    @FindBy(id = "userName")
    private WebElement fullNameInput;

    @FindBy(id = "userEmail")
    private WebElement emailInput;

    @FindBy(id = "currentAddress")
    private WebElement currentAddressInput;

    @FindBy(id = "permanentAddress")
    private WebElement permanentAddressInput;

    // Submit button
    @FindBy(id = "submit")
    private WebElement submitButton;

    // Output section (appears after submit)
    @FindBy(id = "name")
    private WebElement outputName;

    @FindBy(id = "email")
    private WebElement outputEmail;

    public TextBoxPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://demoqa.com/text-box");
    }

    public void enterFullName(String name) {
        type(fullNameInput, name);
    }

    public void enterEmail(String email) {
        type(emailInput, email);
    }

    public void enterCurrentAddress(String address) {
        type(currentAddressInput, address);
    }

    public void enterPermanentAddress(String address) {
        type(permanentAddressInput, address);
    }

    public void clickSubmit() {
        jsClick(submitButton);
    }

    public String getOutputName() {
        return getText(outputName);
    }

    public String getOutputEmail() {
        return getText(outputEmail);
    }
}
