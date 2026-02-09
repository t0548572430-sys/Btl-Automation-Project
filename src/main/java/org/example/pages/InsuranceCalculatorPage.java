package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class InsuranceCalculatorPage extends BtlBasePage {

    @FindBy(css = "input[id$='_rdb_employeType_1']")
    private WebElement yeshivaStudentRadio;

    @FindBy(css = "input[id$='_rdb_Gender_0']")
    private WebElement maleRadio;

    @FindBy(css = "input[id$='_DynDatePicker_BirthDate_Date']")
    private WebElement birthDateField;

    @FindBy(xpath = "//input[@value='המשך'] | //a[contains(text(),'המשך')]")
    private WebElement continueButton;

    @FindBy(css = "input[id$='_rdb_GetNechut_1']")
    private WebElement disabilityNoRadio;

    @FindBy(css = "div[id$='_div_Result'] li")
    private java.util.List<WebElement> resultListItems;

    public InsuranceCalculatorPage(WebDriver driver) {
        super(driver);
    }

    public void fillStepOne(String dateOfBirth) {
        System.out.println("Filling step 1: Yeshiva Student, Male, Date: " + dateOfBirth);

        if (!yeshivaStudentRadio.isSelected()) {
            yeshivaStudentRadio.click();
        }

        if (!maleRadio.isSelected()) {
            maleRadio.click();
        }

        birthDateField.click();
        birthDateField.clear();
        birthDateField.sendKeys(dateOfBirth);

        continueButton.click();
    }
    public void fillStepTwo() {
        System.out.println("Filling step 2: Disability - No");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(disabilityNoRadio));
        if (!disabilityNoRadio.isSelected()) {
            disabilityNoRadio.click();
        }
        wait.until(ExpectedConditions.elementToBeClickable(continueButton));
        continueButton.click();
    }
    public boolean verifyResults(String expectedBtl, String expectedHealth, String expectedTotal) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            wait.until(ExpectedConditions.visibilityOfAllElements(resultListItems));
        } catch (Exception e) {
            System.out.println("Timeout: התוצאות לא הופיעו בזמן!");
            return false;
        }

        if (resultListItems.size() < 3) {
            System.out.println("Error: מצאתי את הרשימה אבל אין בה מספיק שורות!");
            return false;
        }

        String actualBtl = resultListItems.get(0).getText();
        String actualHealth = resultListItems.get(1).getText();
        String actualTotal = resultListItems.get(2).getText();

        System.out.println("נמצאו התוצאות האלו:");
        System.out.println("1. " + actualBtl);
        System.out.println("2. " + actualHealth);
        System.out.println("3. " + actualTotal);

        return actualBtl.contains(expectedBtl) &&
                actualHealth.contains(expectedHealth) &&
                actualTotal.contains(expectedTotal);
    }
    }