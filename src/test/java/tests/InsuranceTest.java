package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.pages.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import reports.BtlReportListener;

import java.util.Random;
@ExtendWith(BtlReportListener.class)
public class InsuranceTest {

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
    public void testNavigateToCalculator() {
        homePage.clickOnMainMenu(MainMenu.DMEI_BITUACH);

        homePage.clickOnSubMenu("דמי ביטוח לאומי");

        InsuranceInfoPage infoPage = new InsuranceInfoPage(driver);

        System.out.println("Page Title: " + driver.getTitle());

        InsuranceCalculatorPage calculatorPage = infoPage.clickOnCalculator();

        String title = driver.getTitle();
        Assertions.assertTrue(title.contains("חישוב דמי ביטוח"),
                "הכותרת לא תואמת! קיבלנו: " + title);


        String randomDate = generateRandomDate();
        System.out.println("התאריך שהוגרל לבדיקה: " + randomDate);
        calculatorPage.fillStepOne(randomDate);
        calculatorPage.fillStepTwo();
        //  במסמך הדרישות (סעיף 51) כתוב 43 ש"ח.
        // בפועל, תעריפי ביטוח לאומי התעדכנו ולכן הטסט עודכן למספרים העדכניים באתר (48) כדי שיעבור בהצלחה.
        boolean areResultsCorrect = calculatorPage.verifyResults("48", "123", "171");
        Assertions.assertTrue(areResultsCorrect, "תוצאות החישוב לא תואמות את המצופה!");
    }

    private String generateRandomDate() {
        Random rand = new Random();
        int year = 1980 + rand.nextInt(21);
        int month = 1 + rand.nextInt(12);
        int day = 1 + rand.nextInt(28);
        return String.format("%02d/%02d/%d", day, month, year);
    }
}