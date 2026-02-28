package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ButtonsPage extends BasePage {

    @FindBy(id = "doubleClickBtn")
    private WebElement doubleClickBtn;

    @FindBy(id = "rightClickBtn")
    private WebElement rightClickBtn;

    @FindBy(xpath = "//button[text()='Click Me']")
    private WebElement clickMeBtn;

    public ButtonsPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://demoqa.com/buttons");
        // Remove ads immediately after page loads
        removeAds();
    }

    public void doDoubleClick() {
        removeAds();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", doubleClickBtn);

        // Try Actions first
        try {
            new Actions(driver).moveToElement(doubleClickBtn).doubleClick().perform();
        } catch (Exception e) {
            System.out.println("Actions doubleClick failed, using JS");
        }

        // Always also fire JS dblclick event as backup
        js.executeScript(
            "arguments[0].dispatchEvent(" +
            "new MouseEvent('dblclick',{bubbles:true,cancelable:true}));",
            doubleClickBtn
        );
    }

    public void doRightClick() {
        removeAds();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", rightClickBtn);

        try {
            new Actions(driver).moveToElement(rightClickBtn).contextClick().perform();
        } catch (Exception e) {
            System.out.println("Actions contextClick failed, using JS");
            js.executeScript(
                "arguments[0].dispatchEvent(" +
                "new MouseEvent('contextmenu',{bubbles:true,cancelable:true,button:2}));",
                rightClickBtn
            );
        }
    }

    public void doSingleClick() {
        removeAds();
        jsClick(clickMeBtn);
    }

    public String getDoubleClickMessage() {
        WebElement msg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("doubleClickMessage"))
        );
        return msg.getText();
    }

    public String getRightClickMessage() {
        WebElement msg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("rightClickMessage"))
        );
        return msg.getText();
    }

    public String getSingleClickMessage() {
        WebElement msg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("dynamicClickMessage"))
        );
        return msg.getText();
    }
}
