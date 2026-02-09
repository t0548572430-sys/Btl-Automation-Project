package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BtlBasePage extends BasePage {

    @FindBy(id = "TopQuestions")
    private WebElement searchField;

    @FindBy(id = "ctl00_SiteHeader_reserve_btnSearch")
    private WebElement searchButton;

    @FindBy(css = ".breadcrumbs")
    private WebElement breadcrumbs;

    public BtlBasePage(WebDriver driver) {

        super(driver);
    }

    public void performSearch(String textToSearch) {
        System.out.println("Performing search for: " + textToSearch);
        searchField.clear();
        searchField.sendKeys(textToSearch);
        searchButton.click();
    }

    public void clickOnMainMenu(MainMenu menu) {
        String menuText = menu.getMenuName();
        System.out.println("Clicking on main menu: " + menuText);
        WebElement menuElement = driver.findElement(By.linkText(menuText));
        menuElement.click();
    }

    public void clickOnSubMenu(String subMenuText) {
        System.out.println("Clicking on sub-menu: " + subMenuText);

        WebElement subMenuElement = driver.findElement(By.partialLinkText(subMenuText));
        subMenuElement.click();
    }

    @FindBy(id = "ctl00_Topmneu_BranchesHyperLink")
    protected WebElement branchesLink;

    public BranchesPage clickOnBranches() {
        System.out.println("Clicking on Branches link...");
        branchesLink.click();

        return new BranchesPage(driver);
    }
    public String getBreadcrumbsText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(breadcrumbs));
        return breadcrumbs.getText();
    }






}