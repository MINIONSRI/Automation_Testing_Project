package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import config.PropertyReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import pages.LoginPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import utils.ExtentManager;

import java.time.Duration;


public class BaseTest {
    private static final Logger log = LogManager.getLogger(BaseTest.class);
    protected static WebDriver driver;
    protected static PropertyReader config;
    // ExtentReports variables
    protected static ExtentReports extent;
    protected static ExtentTest test;
    @BeforeSuite
    public void launchBrowser() throws InterruptedException {
        log.info("Test Started");

        config=new PropertyReader();
        extent = ExtentManager.getInstance();
       PropertyReader.loadProperties("src/test/resources/ConfigDatas/config.properties");
       String browser=config.get("browser").toLowerCase();//chrome
        test = extent.createTest("Launch Browser - " + browser);  // Create test in Extent Report
        switch (browser) {
            case "chrome":
                // Set Chrome options
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--start-maximized");
                options.addArguments("--disable-gpu");
                options.addArguments("--no-sandbox");
                options.addArguments("--disable-extensions");

                // Setup ChromeDriver
                WebDriverManager.chromedriver().setup(); // Or specify version if needed
                driver = new ChromeDriver(options);
                log.info("Chrome browser Initiated");
                test.info("Chrome browser Initiated");
                test.assignAuthor("Sri");

                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;

            default:
                throw new RuntimeException("Unsupported browser: " + browser);
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        log.info("Browser maximized");
        driver.get(config.get("baseUrl"));
        log.info("Url launched"+config.get("baseUrl"));
        test.info("Url launched"+config.get("baseUrl"));

        Thread.sleep(2000);
    }

    @AfterSuite
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
            log.info("browser closed");
            test.info("browser closed");
            ExtentManager.getInstance().flush();

        }
    }


}