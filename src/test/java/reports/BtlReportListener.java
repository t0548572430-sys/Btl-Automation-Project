package reports;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.junit.jupiter.api.extension.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.lang.reflect.Field;

public class BtlReportListener implements BeforeAllCallback, BeforeTestExecutionCallback, TestWatcher, AfterAllCallback {

    private static ExtentReports extent;
    private static ExtentTest test;

    @Override
    public void beforeAll(ExtensionContext context) {
        if (extent == null) {
            ExtentSparkReporter htmlReporter = new ExtentSparkReporter("BtlReport.html");
            extent = new ExtentReports();
            extent.attachReporter(htmlReporter);
            extent.setSystemInfo("Tester", "Student");
        }
    }

    @Override
    public void beforeTestExecution(ExtensionContext context) {
        test = extent.createTest(context.getDisplayName());
    }

    @Override
    public void testSuccessful(ExtensionContext context) {
        test.log(Status.PASS, "הטסט עבר בהצלחה!");
        closeDriver(context);
    }

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        Object testInstance = context.getRequiredTestInstance();
        WebDriver driver = null;
        try {
            Field driverField = testInstance.getClass().getDeclaredField("driver");
            driverField.setAccessible(true);
            driver = (WebDriver) driverField.get(testInstance);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (driver != null) {
            String screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
            String imgHtml = "<br/><img src='data:image/png;base64," + screenshot + "' style='width:400px; height:auto; border: 2px solid red;'/><br/>";
            test.log(Status.FAIL, "הטסט נכשל: " + cause.getMessage() + imgHtml);

        } else {
            test.log(Status.FAIL, "הטסט נכשל: " + cause.getMessage());
        }
        closeDriver(context);
    }

    @Override
    public void afterAll(ExtensionContext context) {
        extent.flush();
    }
    private void closeDriver(ExtensionContext context) {
        try {
            Object testInstance = context.getRequiredTestInstance();
            Field driverField = testInstance.getClass().getDeclaredField("driver");
            driverField.setAccessible(true);
            WebDriver driver = (WebDriver) driverField.get(testInstance);
            if (driver != null) {
                driver.quit();
            }
        } catch (Exception e) {
        }
    }
}