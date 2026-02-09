package tests;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.pages.HomePage;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import reports.BtlReportListener;

import java.time.Duration;

@ExtendWith(BtlReportListener.class)
public class SearchTest {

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
    public void testSearchFunctionality() {
        String searchTerm = "חישוב סכום דמי לידה ליום";
        String expectedPrefix = "תוצאות חיפוש עבור";
        homePage.performSearch(searchTerm);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement pageHeading = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[contains(text(), '" + expectedPrefix + "')]")
        ));
        String actualText = pageHeading.getText();
        System.out.println("הכותרת שנמצאה (h2): " + actualText);
        Assertions.assertTrue(actualText.contains(expectedPrefix) && actualText.contains(searchTerm),
                "הטסט נכשל! הכותרת לא תקינה.\nציפינו לראות: " + expectedPrefix + " " + searchTerm + "\nבפועל קיבלנו: " + actualText);
    }


}