package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.ArrayList;

public class WindowsPage extends BasePage {

    @FindBy(id = "tabButton")
    private WebElement newTabBtn;

    @FindBy(id = "windowButton")
    private WebElement newWindowBtn;

    public WindowsPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://demoqa.com/browser-windows");
    }

    public void clickNewTab() {
        click(newTabBtn);
    }

    public void clickNewWindow() {
        click(newWindowBtn);
    }

    // Switch to the newly opened tab or window
    public void switchToNewWindow() {
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(tabs.size() - 1));
    }

    // Switch back to the first tab
    public void switchToFirstWindow() {
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(0));
    }

    public String getNewPageHeading() {
        return driver.findElement(By.id("sampleHeading")).getText();
    }

    public void closeCurrentWindowAndSwitch() {
        driver.close();
        switchToFirstWindow();
    }
}
