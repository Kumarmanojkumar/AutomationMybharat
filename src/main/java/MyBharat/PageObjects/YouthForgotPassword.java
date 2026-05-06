package MyBharat.PageObjects;

import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import MyBharat.AbstractComponents.AbstractComponents;

public class YouthForgotPassword extends AbstractComponents {

    WebDriverWait wait;
    String email;

    // ================= LOCATORS =================

    @FindBy(xpath = "//nav[@id='mobile-menu']//button[@id='btnGroupDrop1']")
    WebElement menuButtonLogin;

    @FindBy(id = "login_with_pwd")
    WebElement loginWithPassword;

    @FindBy(id = "forgot_password")
    WebElement forgotPassword;

    @FindBy(id = "user_mobile_header")
    WebElement inputEmailorMobile;

    @FindBy(css = "button.generate_otp_header")
    WebElement getOTP;

    @FindBy(id = "btn-verify-otp-header")
    WebElement verifyOTP;

    @FindBy(id = "newPwd")
    WebElement newPassword;

    @FindBy(id = "confirmPwd")
    WebElement confirmNewPassword;

    @FindBy(id = "updatePwdButton")
    WebElement updatePasswordButton;

    @FindBy(xpath = "//div[@id='successModal']//button[@aria-label='Close']")
    WebElement closePopUp;

    // ================= CONSTRUCTOR =================

    public YouthForgotPassword(WebDriver driver) {
        super(driver);
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(driver, this);
    }

    // ================= MAIN METHOD =================

    public void forgetPassword() {

        // ---------- Open Forgot Password ----------
        wait.until(ExpectedConditions.elementToBeClickable(menuButtonLogin)).click();
        wait.until(ExpectedConditions.elementToBeClickable(loginWithPassword)).click();
        wait.until(ExpectedConditions.elementToBeClickable(forgotPassword)).click();

        email = AbstractComponents.getLastSavedEmailFromExcel().trim();

        wait.until(ExpectedConditions.visibilityOf(inputEmailorMobile)).sendKeys(email);

        wait.until(ExpectedConditions.elementToBeClickable(getOTP)).click();

        sleep(5000); // wait for email generation

        String mainWindow = driver.getWindowHandle();

        // ---------- Open Yopmail ----------
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://yopmail.com/");

        String prefix = email.split("@")[0];

        WebElement inbox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("login")));

        inbox.clear();
        inbox.sendKeys(prefix);
        inbox.sendKeys(Keys.ENTER);

        String otp = null;

        // ---------- Open Inbox Frame ----------
        driver.switchTo().defaultContent();
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("ifinbox"));

        WebElement latestMail = null;

        for (int i = 0; i < 10; i++) {

            try {

                latestMail = wait.until(ExpectedConditions
                        .visibilityOfElementLocated(By.xpath("(//div[contains(@class,'m')])[1]")));

                latestMail.click();
                break;

            } catch (Exception e) {

                driver.switchTo().defaultContent();
                driver.findElement(By.id("refresh")).click();

                sleep(3000);

                driver.switchTo().frame("ifinbox");
            }
        }

        // ---------- Read Mail Body ----------

        driver.switchTo().defaultContent();
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("ifmail"));

        WebElement bodyElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

        for (int i = 0; i < 15; i++) {

            String body = bodyElement.getText();

            Matcher matcher = Pattern.compile("\\b\\d{6}\\b").matcher(body);

            if (matcher.find()) {

                otp = matcher.group();
                System.out.println("Extracted OTP: " + otp);
                break;
            }

            sleep(2000);
        }

        if (otp == null) {
            throw new RuntimeException("OTP not found in email");
        }

        // ---------- Close Yopmail ----------
        driver.close();

        driver.switchTo().window(mainWindow);

        // ---------- Enter OTP ----------

        for (int i = 0; i < otp.length(); i++) {

            WebElement otpBox = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("otp-field-" + (i + 1))));

            otpBox.sendKeys(String.valueOf(otp.charAt(i)));
        }

        wait.until(ExpectedConditions.elementToBeClickable(verifyOTP)).click();

        // ---------- Update Password ----------

        wait.until(ExpectedConditions.visibilityOf(newPassword)).sendKeys("Pass@123456");

        confirmNewPassword.sendKeys("Pass@123456");

        wait.until(ExpectedConditions.elementToBeClickable(updatePasswordButton)).click();

        wait.until(ExpectedConditions.elementToBeClickable(closePopUp)).click();
    }

    // reusable sleep method
    private void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (Exception e) {
        }
    }
}