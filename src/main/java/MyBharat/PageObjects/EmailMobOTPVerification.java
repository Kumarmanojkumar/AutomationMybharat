package MyBharat.PageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.github.javafaker.Faker;

import MyBharat.AbstractComponents.AbstractComponents;

public class EmailMobOTPVerification extends AbstractComponents {
	
	
    WebDriverWait wait;
    Faker faker = new Faker();

    String email;

    // ================= LOCATORS =================

    @FindBy(xpath = "//span[@class='fontchange']")
    private WebElement registerNow;

    @FindBy(xpath = "//button[contains(@class,'yuva_register_as_youth_btn')]")
    private WebElement register;

    @FindBy(xpath = "(//input[@id='user_mobile'])[1]")
    private WebElement enterMobileEmail;

    @FindBy(css = "button.generate_otp")
    private WebElement getOTP;

    @FindBy(xpath = "(//input[@id='otp-field-1'])[1]")
    private WebElement otpField;

    @FindBy(id = "btn-verify-otp")
    private WebElement verifyOtp;

    // ================= CONSTRUCTOR =================

     public EmailMobOTPVerification(WebDriver driver) {
    	 super(driver);
			/* this.driver = driver; */
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);

     // Generate random full name using Faker library
     // Example: "Elton Nienow Sr."
     email = faker.name().fullName()

             // Remove spaces, dots(.) and apostrophes(') 
             // to make it a valid email username
             .replaceAll("[ .']", "") 

             // Append yopmail domain to create test email
             + "@yopmail.com";

     // Print generated email in console
     System.out.println("Generated Email: " + email);
    }

    // ================= BUSINESS METHOD =================

    public void registerAndVerifyOTP() {

        // Click Register Now
        wait.until(ExpectedConditions.visibilityOf(registerNow)).click();

        wait.until(ExpectedConditions.visibilityOf(register)).click();

        // Enter Email
        wait.until(ExpectedConditions.visibilityOf(enterMobileEmail));
        enterMobileEmail.sendKeys(email);

        wait.until(ExpectedConditions.elementToBeClickable(getOTP)).click();

        // ================= YOPMAIL FLOW =================

        String mainWindow = driver.getWindowHandle();

     // Open a new browser tab
        driver.switchTo().newWindow(WindowType.TAB);

        // Navigate to Yopmail temporary email service
        driver.get("https://yopmail.com/");

        // Extract email prefix (before @ symbol)
        // Example: testuser@yopmail.com → testuser
        String prefix = email.split("@")[0];


        // Wait until inbox input field is visible and enter email prefix
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login")))
                .sendKeys(prefix);

        // Click arrow button to open mailbox
        driver.findElement(By.cssSelector(".material-icons-outlined.f36")).click();


        // Wait for advertisement popup to disappear (if it appears)
        wait.until(driver -> {
            try {
                WebElement popup = driver.findElement(By.id("r_parent"));
                return !popup.isDisplayed(); // Continue when popup is hidden
            } catch (Exception e) {
                return true; // If popup not present, continue execution
            }
        });


        // Wait until Refresh button is clickable
        WebElement refreshBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("refresh"))
        );

        // Click refresh to load latest email containing OTP
        refreshBtn.click();


        // Switch driver control to email iframe where mail content exists
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("ifmail"));


        // Wait until OTP message paragraph becomes visible
        WebElement otpTextElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//p[contains(text(),'Your one-time password')]")
                )
        );


        // Capture full OTP message text
        String otpText = otpTextElement.getText();


        // Extract OTP value from message text
        // Example text: "Your one-time password is 123456."
        String otp = otpText.split("\\.")[0]   // Remove text after dot
                .split(" is ")[1]              // Extract number after "is"
                .trim();                       // Remove extra spaces


        // Print OTP in console for debugging
        System.out.println("OTP: " + otp);


        // Close Yopmail tab after fetching OTP
        driver.close();


        // Switch back to original application window
        driver.switchTo().window(mainWindow);


        // Wait until OTP input field is visible
        wait.until(ExpectedConditions.visibilityOf(otpField));

        // Enter extracted OTP into application
        otpField.sendKeys(otp);


        // Wait until Verify OTP button is clickable and click it
        wait.until(ExpectedConditions.elementToBeClickable(verifyOtp)).click();
    }

}
