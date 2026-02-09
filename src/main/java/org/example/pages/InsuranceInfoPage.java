package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class InsuranceInfoPage extends BtlBasePage {

    @FindBy(linkText = "מחשבון לחישוב דמי הביטוח")
    private WebElement calculatorLink;

    public InsuranceInfoPage(WebDriver driver) {
        super(driver);
    }

    public InsuranceCalculatorPage clickOnCalculator() {
        System.out.println("Clicking on Insurance Calculator link...");
        calculatorLink.click();

        return new InsuranceCalculatorPage(driver);
    }
}