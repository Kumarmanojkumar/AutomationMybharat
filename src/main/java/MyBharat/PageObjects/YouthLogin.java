package MyBharat.PageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import MyBharat.AbstractComponents.AbstractComponents;

public class YouthLogin extends AbstractComponents {

    WebDriver driver;
    WebDriverWait wait;

    // Locators
    @FindBy(xpath = "//span[normalize-space()='Sign In']")
    WebElement signinLink;

    @FindBy(id = "login_with_pwd")
    WebElement loginWithPassword;

    @FindBy(id = "username")
    WebElement emailInput;

    @FindBy(id = "password")
    WebElement passwordInput;

    @FindBy(id = "consentCheck2")
    WebElement termsCheckbox;

    @FindBy(id = "signInButton")
    WebElement signInButton;

    public YouthLogin(WebDriver driver) {
        super(driver);
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    public void loginanyYouth() {

        // Open login flow
        wait.until(ExpectedConditions.elementToBeClickable(signinLink)).click();
        wait.until(ExpectedConditions.elementToBeClickable(loginWithPassword)).click();

//        // Fetch email from Excel
		/* String email = AbstractComponents.getRandomEmailFromExcelUsingFaker(); */
        
      

        // Fetch password from properties
        String password = getProperty("password");
        String email = getProperty("email");

		/*
		 * if (email == null || email.trim().isEmpty()) { throw new
		 * RuntimeException("Email is missing from Excel."); }
		 */
        email = email.trim();
        password = password.trim();

        // Fill credentials
        wait.until(ExpectedConditions.visibilityOf(emailInput)).sendKeys(email);
        wait.until(ExpectedConditions.visibilityOf(passwordInput)).sendKeys(password);

        System.out.println("Email = [" + email + "]");
        System.out.println("Password = [" + password + "]");

        // Accept terms if not checked
        if (!termsCheckbox.isSelected()) {
            termsCheckbox.click();
        }

        // Click Sign In
        wait.until(ExpectedConditions.elementToBeClickable(signInButton)).click();
    }
}