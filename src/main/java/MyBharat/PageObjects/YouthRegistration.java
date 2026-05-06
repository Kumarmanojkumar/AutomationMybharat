package MyBharat.PageObjects;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

import com.github.javafaker.Faker;

import MyBharat.AbstractComponents.AbstractComponents;

public class YouthRegistration extends AbstractComponents {

    WebDriver driver;
    Faker faker = new Faker();
    Random random = new Random();
    WebDriverWait wait;

    // ================== CONSTRUCTOR ==================
    public YouthRegistration(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ================== LOCATORS ==================

    // Personal Info
    @FindBy(id = "firstname")
    private WebElement firstName;

    @FindBy(id = "lastname")
    private WebElement lastName;

    @FindBy(id = "dobDD")
    private WebElement dobDD;

    @FindBy(id = "dobMM")
    private WebElement dobMM;

    @FindBy(id = "dobYYYY")
    private WebElement dobYYYY;

    @FindBy(id = "gender")
    private WebElement gender;

    @FindBy(id = "caste_category")
    private WebElement casteCategory;

    @FindBy(id = "disability")
    private WebElement pwdYes;

    @FindBy(id = "pwd_type")
    private WebElement pwdType;

    @FindBy(id = "state")
    private WebElement youthState;

    @FindBy(id = "district")
    private WebElement youthDistrict;

    // Address
    @FindBy(xpath = "(//input[@id='flexRadioDefault1'])[1]")
    private WebElement urban;

    @FindBy(xpath = "(//input[@id='flexRadioDefault2'])[1]")
    private WebElement rural;

    @FindBy(id = "ulb")
    private WebElement ulb;

    @FindBy(id = "pincode_urban")
    private WebElement urbanPincode;

    @FindBy(id = "pincode_rural")
    private WebElement ruralPincode;

    @FindBy(xpath = "(//div[normalize-space()='Search and select a block'])[1]")
    private WebElement blockPlaceholder;

    @FindBy(xpath = "(//div[contains(@class,'choices')]/input)[1]")
    private WebElement blockInput;

    @FindBy(xpath = "//div[contains(@class,'choices__placeholder') and contains(text(),'panchayat')]")
    private WebElement panchayatPlaceholder;

    @FindBy(xpath = "(//div[contains(@class,'choices')]/input)[2]")
    private WebElement panchayatInput;

    @FindBy(xpath = "//div[contains(@class,'choices__placeholder') and contains(text(),'village')]")
    private WebElement villagePlaceholder;

    @FindBy(xpath = "(//div[contains(@class,'choices')]/input)[3]")
    private WebElement villageInput;

    // Education
    @FindBy(xpath = "(//input[@id='NSS'])[1]")
    private WebElement yuvaType;

    @FindBy(id = "qualification")
    private WebElement highestQualification;

    @FindBy(id = "institution_type")
    private WebElement institutionType;

    @FindBy(id = "institution_state")
    private WebElement schoolState;

    @FindBy(id = "institution_district")
    private WebElement schoolDistrict;

    // Institution (Missing earlier - Added now)
    @FindBy(xpath = "(//div[normalize-space()='Search and select an institution'])[1]")
    private WebElement institutionPlaceholder;

    @FindBy(xpath = "(//div[contains(@class,'choices')]/input)[4]")
    private WebElement institutionInput;

    // Sport (Missing earlier - Added now)
    @FindBy(xpath = "//div[contains(@class,'choices__placeholder') and contains(text(),'sport')]")
    private WebElement sportPlaceholder;

    @FindBy(xpath = "(//div[contains(@class,'choices')]/input)[5]")
    private WebElement sportInput;

    @FindBy(id = "khel_participate")
    private WebElement participate;

    @FindBy(xpath = "(//input[@id='defaultCheck1'])[1]")
    private WebElement consent;

    @FindBy(id = "registrationButton")
    private WebElement submit;

    // ================== MAIN METHOD ==================

    public void fillRegistrationForm() {

        // First Name & Last Name
        firstName.sendKeys(faker.name().firstName());
        lastName.sendKeys(faker.name().lastName());

        // DOB
        dobDD.sendKeys(String.valueOf(faker.number().numberBetween(1, 28)));
        dobMM.sendKeys(String.valueOf(faker.number().numberBetween(1, 12)));
        dobYYYY.sendKeys("2002");

        // Gender
        new Select(gender).selectByVisibleText(
                faker.options().option("Male", "Female", "Others")
        );

        // Caste Category
        selectRandomOption(casteCategory);

        // PWD (Random)
        if (faker.bool().bool()) {
            if (!pwdYes.isSelected()) {
                pwdYes.click();
            }
            wait.until(ExpectedConditions.visibilityOf(pwdType));
            new Select(pwdType).selectByIndex(1);
        }

       
     // Select State
        new Select(youthState).selectByIndex(1);

        // WAIT until district options are loaded
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.xpath("//select[@id='district']/option"), 1));

        // Now select district
        new Select(youthDistrict).selectByIndex(1);


        // Address Section
        urban.click();

        Select ulbDropdown = new Select(ulb);
        if (ulbDropdown.getOptions().size() > 1) {
            ulbDropdown.selectByIndex(1);
            urbanPincode.sendKeys(
                    String.valueOf(faker.number().numberBetween(100000, 999999))
            );
        } else {
            rural.click();

            wait.until(ExpectedConditions.elementToBeClickable(blockPlaceholder)).click();
            wait.until(ExpectedConditions.visibilityOf(blockInput))
                    .sendKeys("a", Keys.ENTER);

            wait.until(ExpectedConditions.elementToBeClickable(panchayatPlaceholder)).click();
            wait.until(ExpectedConditions.visibilityOf(panchayatInput))
                    .sendKeys("a", Keys.ENTER);

            scrollByPixel(0, 800);

            wait.until(ExpectedConditions.elementToBeClickable(villagePlaceholder)).click();
            wait.until(ExpectedConditions.visibilityOf(villageInput))
                    .sendKeys("a", Keys.ENTER);

            ruralPincode.sendKeys(
                    String.valueOf(faker.number().numberBetween(100000, 999999))
            );
        }

        // Education Section
        yuvaType.click();
        new Select(highestQualification).selectByIndex(4);
        new Select(institutionType).selectByIndex(1);
        new Select(schoolState).selectByIndex(2);
        new Select(schoolDistrict).selectByIndex(2);

        // Institution
		
		  wait.until(ExpectedConditions.elementToBeClickable(institutionPlaceholder)).
		  click(); wait.until(ExpectedConditions.visibilityOf(institutionInput))
		  .sendKeys("s", Keys.ENTER);
		 
		/*
		 * institutionInput.sendKeys("s");
		 * 
		 * wait.until(ExpectedConditions.visibilityOfElementLocated(
		 * By.cssSelector(".choices__list--dropdown .choices__item") )).click();
		 */

        
        // Sport
        wait.until(ExpectedConditions.elementToBeClickable(sportPlaceholder)).click();
        wait.until(ExpectedConditions.visibilityOf(sportInput))
                .sendKeys("B", Keys.ENTER);

        // Participation & Consent
        participate.click();
        ((JavascriptExecutor) driver)
        .executeScript("arguments[0].click();", consent);


        // Submit
        wait.until(ExpectedConditions.elementToBeClickable(submit));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", submit);
        
        try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        List<WebElement> errors =
                driver.findElements(By.cssSelector(".invalid-feedback, .error, .text-danger"));

        if (!errors.isEmpty()) {
            System.out.println("========= VALIDATION ERRORS =========");
            for (WebElement e : errors) {
                System.out.println(e.getText());
            }
        }


    }

    // ================== REUSABLE METHOD ==================

    public void selectRandomOption(WebElement element) {
        Select select = new Select(element);
        List<WebElement> options = select.getOptions();

        if (options.size() > 1) {
            int randomIndex = random.nextInt(options.size() - 1) + 1;
            select.selectByIndex(randomIndex);
        }
    }
}