# Simple Selenium + TestNG Project for DemoQA

Clean, simple automation project for demoqa.com.
No complex setup. Just works out of the box.

## Prerequisites
- Java 11 or higher
- Maven
- Google Chrome browser
- Internet connection

## How to Run

### Run all tests
```
mvn test
```

### Run one specific test class
```
mvn test -Dtest=TextBoxTest
mvn test -Dtest=ButtonsTest
mvn test -Dtest=AlertsTest
```

## Project Structure
```
src/test/java/
    pages/          One class per webpage
        BasePage        Common actions (click, type, jsClick)
        TextBoxPage     demoqa.com/text-box
        RadioButtonPage demoqa.com/radio-button
        CheckBoxPage    demoqa.com/checkbox
        WebTablePage    demoqa.com/webtables
        ButtonsPage     demoqa.com/buttons
        AlertsPage      demoqa.com/alerts
        WindowsPage     demoqa.com/browser-windows
        PracticeFormPage demoqa.com/automation-practice-form

    tests/          One test class per page
        BaseTest        Opens and closes browser for every test
        TextBoxTest
        RadioButtonTest
        CheckBoxTest
        WebTableTest    Uses @DataProvider
        ButtonsTest
        AlertsTest
        WindowsTest
        PracticeFormTest

src/test/resources/
    testng.xml      Defines which tests to run
```

## Selenium Concepts Covered
- WebDriver setup with WebDriverManager
- Implicit and Explicit Waits
- Page Object Model with @FindBy
- Actions class (double click, right click)
- JavaScript Executor (jsClick, removeAds, scrollIntoView)
- Alert handling (accept, dismiss, prompt)
- Window and Tab switching
- @DataProvider for data driven testing

## Common Issues

### CDP Warning in console
This warning is harmless, tests still run fine:
`WARNING: Unable to find CDP implementation matching 145`

### Ad overlay issues on demoqa.com
The BasePage.removeAds() method handles this automatically
by removing ad iframes before interacting with buttons.
