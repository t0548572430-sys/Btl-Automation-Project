package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AvtalaPage extends BtlBasePage {

    public AvtalaPage(WebDriver driver) {
        super(driver);
    }

    public UnemploymentCalculatorPage navigateToCalculator() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement mainCalcLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.partialLinkText("מחשבוני דמי אבטלה")));
        mainCalcLink.click();
        WebElement subCalcLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.partialLinkText("חישוב דמי אבטלה")));

        subCalcLink.click();

        return new UnemploymentCalculatorPage(driver);
    }
}