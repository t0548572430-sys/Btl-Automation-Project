package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.pages.BranchDetailsPage;
import org.example.pages.BranchesPage;
import org.example.pages.HomePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import reports.BtlReportListener;

@ExtendWith(BtlReportListener.class)
public class BranchesTest {

    private WebDriver driver;
    private HomePage homePage;

    @BeforeEach
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.btl.gov.il/");
        homePage = new HomePage(driver);
    }

    @Test
    public void testBranchInfo() {
        BranchesPage branchesPage = homePage.clickOnBranches();

        BranchDetailsPage branchDetailsPage = branchesPage.clickOnBranchName("ירושלים");

        Assertions.assertTrue(branchDetailsPage.isAddressDisplayed(), "פרטי כתובת לא מוצגים!");
        Assertions.assertTrue(branchDetailsPage.isReceptionHoursDisplayed(), "פרטי קבלת קהל לא מוצגים!");
        Assertions.assertTrue(branchDetailsPage.isPhoneInfoDisplayed(), "פרטי מענה טלפוני לא מוצגים!");
    }
}