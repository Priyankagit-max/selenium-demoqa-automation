package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class CheckBoxPage extends BasePage {

    @FindBy(css = "button[title='Expand all']")
    private WebElement expandAllBtn;

    @FindBy(css = ".rct-checkbox")
    private List<WebElement> checkboxes;

    @FindBy(css = ".text-success")
    private List<WebElement> selectedItems;

    public CheckBoxPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://demoqa.com/checkbox");
    }

    public void expandAll() {
        jsClick(expandAllBtn);
    }

    public void selectHomeCheckbox() {
        if (!checkboxes.isEmpty()) {
            jsClick(checkboxes.get(0));
        }
    }

    public int getSelectedCount() {
        return selectedItems.size();
    }

    public List<String> getSelectedNames() {
        return selectedItems.stream()
                .map(WebElement::getText)
                .collect(java.util.stream.Collectors.toList());
    }
}
