package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class UnemploymentCalculatorPage extends BtlBasePage {

    @FindBy(css = "input[id$='_DynDatePicker_PiturimDate_Date']")
    private WebElement stopWorkDateInput;

    @FindBy(css = "input[id$='_rdb_age_1']")
    private WebElement ageOver28Radio;

    @FindBy(css = "input[id$='_StartNextButton']")
    private WebElement continueButton;

    @FindBy(css = "input[id$='_Txt_Sallary']")
    private java.util.List<WebElement> salaryInputs;

    @FindBy(css = "input[id$='_StepNextButton']")
    private WebElement calculateButton;

    @FindBy(css = "div.CalcResult.ResultText li")
    private java.util.List<WebElement> resultListItems;

    public UnemploymentCalculatorPage(WebDriver driver) {
        super(driver);
    }

    public void fillStepOne(String date) {
        System.out.println("Unemployment Calc: Filling step 1...");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOf(stopWorkDateInput));
        stopWorkDateInput.click();
        stopWorkDateInput.clear();
        stopWorkDateInput.sendKeys(date);

        if (!ageOver28Radio.isSelected()) {
            ageOver28Radio.click();
        }
        wait.until(ExpectedConditions.elementToBeClickable(continueButton));
        continueButton.click();
    }

    public void fillSalariesAndCalculate(String salaryAmount) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        By salarySelector = By.cssSelector("input[id$='_Txt_Sallary']");
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(salarySelector, 0));
        java.util.List<WebElement> salaryFields = driver.findElements(salarySelector);
        int monthsToFill = Math.min(salaryFields.size(), 6);

        for (int i = 0; i < monthsToFill; i++) {
            WebElement field = salaryFields.get(i);
            wait.until(ExpectedConditions.elementToBeClickable(field));
            field.clear();
            field.sendKeys(salaryAmount);
        }

        System.out.println("מילאתי " + monthsToFill + " חודשים. ניגש לכפתור חישוב...");

        WebElement btn = driver.findElement(By.cssSelector("input[id$='_StepNextButton']"));
        wait.until(ExpectedConditions.elementToBeClickable(btn));
        btn.click();
    }

    public boolean verifyCalculationResults() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        try {
            wait.until(ExpectedConditions.visibilityOfAllElements(resultListItems));

            if (resultListItems.isEmpty()) {
                System.out.println("Error: רשימת התוצאות ריקה!");
                return false;
            }
            boolean foundAvgWage = false;
            boolean foundDailyBenefit = false;
            boolean foundMonthlyBenefit = false;

            for (WebElement item : resultListItems) {
                String text = item.getText();

                boolean hasNumbers = text.matches(".*\\d.*");

                if (text.contains("שכר יומי ממוצע") && hasNumbers) {
                    foundAvgWage = true;
                    System.out.println("V - נמצא שכר יומי: " + text);
                }
                if (text.contains("דמי אבטלה ליום") && hasNumbers) {
                    foundDailyBenefit = true;
                    System.out.println("V - נמצא דמי אבטלה ליום: " + text);
                }
                if (text.contains("דמי אבטלה לחודש") && hasNumbers) {
                    foundMonthlyBenefit = true;
                    System.out.println("V - נמצא דמי אבטלה לחודש: " + text);
                }
            }
            return foundAvgWage && foundDailyBenefit && foundMonthlyBenefit;

        } catch (Exception e) {
            System.out.println("Error verifying results: " + e.getMessage());
            return false;
        }
    }
}