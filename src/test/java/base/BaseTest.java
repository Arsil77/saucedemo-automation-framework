package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import utils.ExtentReportManager;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;

public class BaseTest {

    protected WebDriver driver;

    @BeforeSuite
    public void initReport() {
        ExtentReportManager.getReportInstance();
    }

    @BeforeMethod
    public void setUp(java.lang.reflect.Method method) {
        ExtentReportManager.createTest(method.getName());

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        
        options.addArguments("--disable-features=PasswordLeakDetection");
        options.setExperimentalOption("prefs", java.util.Map.of(
        	    "credentials_enable_service", false,
        	    "profile.password_manager_enabled", false,
        	    "profile.password_manager_leak_detection", false
        	));
        	options.addArguments("--incognito");

        // GitHub Actions sets the "CI" environment variable automatically.
        // If it's present, we run Chrome headless (no visible window).
        boolean isCI = System.getenv("CI") != null;
        if (isCI) {
            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--window-size=1920,1080");
        }

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        ExtentTest test = ExtentReportManager.getTest();

        if (result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, "Test Failed: " + result.getThrowable());
            try {
                String screenshotPath = captureScreenshot(result.getName());
                test.addScreenCaptureFromPath(screenshotPath);
            } catch (Exception e) {
                test.log(Status.WARNING, "Could not attach screenshot: " + e.getMessage());
            }
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, "Test Passed");
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.log(Status.SKIP, "Test Skipped");
        }

        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite
    public void flushReport() {
        ExtentReportManager.getReportInstance().flush();
    }

    private String captureScreenshot(String testName) throws Exception {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        String destPath = System.getProperty("user.dir") + "/reports/screenshots/" + testName + ".png";
        Files.createDirectories(Paths.get(System.getProperty("user.dir") + "/reports/screenshots"));
        Files.copy(source.toPath(), Paths.get(destPath));
        return destPath;
    }
}