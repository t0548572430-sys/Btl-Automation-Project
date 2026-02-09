package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.pages.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import reports.BtlReportListener;

@ExtendWith(BtlReportListener.class)
public class UnemploymentTest {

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
    public void testUnemploymentCalculator() {
        homePage.clickOnMainMenu(MainMenu.KITZBAOT);
        homePage.clickOnSubMenu("אבטלה");

        AvtalaPage avtalaPage = new AvtalaPage(driver);

        UnemploymentCalculatorPage calcPage = avtalaPage.navigateToCalculator();
        String yesterday = java.time.LocalDate.now().minusDays(1)
                .format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        calcPage.fillStepOne(yesterday);
        calcPage.fillSalariesAndCalculate("10000");

        boolean isResultsDisplayed = calcPage.verifyCalculationResults();

        Assertions.assertTrue(isResultsDisplayed, "לא כל נתוני התוצאות הופיעו על המסך!");
    }



}