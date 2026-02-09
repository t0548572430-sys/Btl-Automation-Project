package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BranchesPage extends BtlBasePage {

    public BranchesPage(WebDriver driver) {
        super(driver);

        if (!driver.getTitle().contains("סניפים וערוצי שירות")) {
            System.out.println("Warning: We are not on the Branches page!");
        }
    }

    public BranchDetailsPage clickOnBranchName(String branchName) {
        System.out.println("Clicking on branch: " + branchName);
        driver.findElement(By.linkText(branchName)).click();
        return new BranchDetailsPage(driver);
    }
}