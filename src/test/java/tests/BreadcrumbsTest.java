package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.pages.BtlBasePage;
import org.example.pages.HomePage;
import org.example.pages.MainMenu;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import reports.BtlReportListener;

@ExtendWith(BtlReportListener.class)
public class BreadcrumbsTest {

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

    @ParameterizedTest
    @CsvSource({
            "מילואים, מילואים",
            "ילדים  , ילדים",
            "זקנה  , זקנה",
            "נכות כללית, נכות",
            " ניידות , ניידות"
    })
    public void testBreadcrumbsNavigation(String subMenuName, String expectedText) {

        System.out.println("בודק את הדף: " + subMenuName);

        homePage.clickOnMainMenu(MainMenu.KITZBAOT);
        homePage.clickOnSubMenu(subMenuName);
        BtlBasePage basePage = new BtlBasePage(driver) {};
        String currentBreadcrumbs = basePage.getBreadcrumbsText();
        System.out.println("הניווט שמופיע באתר: " + currentBreadcrumbs);
        Assertions.assertTrue(currentBreadcrumbs.contains(expectedText),
                "שגיאה: הגענו לדף הלא נכון! ציפינו ל-" + expectedText);
    }

}