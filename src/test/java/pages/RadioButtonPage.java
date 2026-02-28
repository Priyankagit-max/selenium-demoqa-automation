package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RadioButtonPage extends BasePage {

    @FindBy(css = "label[for='yesRadio']")
    private WebElement yesLabel;

    @FindBy(css = "label[for='impressiveRadio']")
    private WebElement impressiveLabel;

    @FindBy(css = ".text-success")
    private WebElement successText;

    public RadioButtonPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://demoqa.com/radio-button");
    }

    public void selectYes() {
        click(yesLabel);
    }

    public void selectImpressive() {
        click(impressiveLabel);
    }

    // Check if No radio is disabled by reading the input attribute
    public boolean isNoRadioDisabled() {
        WebElement noInput = driver.findElement(By.id("noRadio"));
        String disabled = noInput.getAttribute("disabled");
        return disabled != null;
    }

    public String getSuccessMessage() {
        return getText(successText);
    }
}
