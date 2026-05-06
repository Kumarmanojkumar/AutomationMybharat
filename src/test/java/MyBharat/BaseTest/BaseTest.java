package MyBharat.BaseTest;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import MyBharat.AbstractComponents.AbstractComponents;
import MyBharat.PageObjects.LandingPage;
import MyBharat.Utils.ExtentsReports;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

    protected WebDriver driver;
    protected static ExtentReports extentreport;
	protected static ExtentTest test;
    
	@BeforeSuite
	public void SetupExtentReport() {
	    extentreport = ExtentsReports.getExtentReport();
	}

    @BeforeClass
    public void setup() {

        String browser = AbstractComponents.getProperty("browser");

        switch (browser.toLowerCase()) {

        case "chrome":

        	// Setup ChromeDriver automatically using WebDriverManager
        	WebDriverManager.chromedriver().setup();

        	// Create download folder path inside your project directory
        	// System.getProperty("user.dir") gives current project root path
        	String downloadPath = System.getProperty("user.dir") + "\\DownLoad";

        	// Create the folder if it does not already exist
        	new File(downloadPath).mkdirs();

        	// Create ChromeOptions object to customize browser behavior
        	ChromeOptions options = new ChromeOptions();

        	// Start browser in maximized mode
        	options.addArguments("--start-maximized");

        	// Disable popup blocking (sometimes needed for download triggers)
        	options.addArguments("--disable-popup-blocking");

        	// Create a HashMap to store Chrome download preferences
        	HashMap<String, Object> prefs = new HashMap<>();

        	// Set custom download directory (instead of system Downloads folder)
        	prefs.put("download.default_directory", downloadPath);

        	// Disable download confirmation popup
        	prefs.put("download.prompt_for_download", false);

        	// Allow directory upgrade if needed (prevents some permission issues)
        	prefs.put("download.directory_upgrade", true);

        	// Force Chrome to download PDFs instead of opening in browser tab
        	// ⭐ This is the most important line for PDF automation
        	prefs.put("plugins.always_open_pdf_externally", true);

        	// Enable safe browsing (required for automatic downloads)
        	prefs.put("safebrowsing.enabled", true);

        	// Attach the preferences to ChromeOptions
        	options.setExperimentalOption("prefs", prefs);

        	// Launch Chrome browser with all above configurations
        	driver = new ChromeDriver(options);

            break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;

            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;

            default:
                throw new RuntimeException("Browser not supported: " + browser);
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        //  OPEN APPLICATION HERE
        
		/*
		 * LandingPage landingPage = new LandingPage(driver);
		 * landingPage.openApplication();
		 */
    }

    
    

	
    @AfterClass
    public void tearDown() {

        if (driver != null) {
			 driver.quit(); 
        }

        
    }

	 
	 @AfterSuite
	 
	 public void flushReport() {
	 extentreport.flush();
	 }

}