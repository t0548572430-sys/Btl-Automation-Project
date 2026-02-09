package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BranchDetailsPage extends BtlBasePage {


    @FindBy(xpath = "//*[contains(text(), 'כתובת')]")
    private WebElement addressInfo;

    @FindBy(className = "KabalatKahal")
    private WebElement receptionHoursInfo;

    @FindBy(xpath = "//*[contains(text(), 'מענה טלפוני')]")
    private WebElement phoneInfo;

    public BranchDetailsPage(WebDriver driver) {
        super(driver);
    }


    public boolean isAddressDisplayed() {
        return addressInfo.isDisplayed();
    }

    public boolean isReceptionHoursDisplayed() {
        return receptionHoursInfo.isDisplayed();
    }

    public boolean isPhoneInfoDisplayed() {
        return phoneInfo.isDisplayed();
    }
}