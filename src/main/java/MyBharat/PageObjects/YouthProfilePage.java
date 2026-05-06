package MyBharat.PageObjects;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;

import com.github.javafaker.File;

import MyBharat.AbstractComponents.AbstractComponents;


public class YouthProfilePage extends AbstractComponents {

    private static final AbstractComponents FileUploadUtil = null;
	WebDriver driver;
    WebDriverWait wait;
    Random random = new Random();

    public YouthProfilePage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ================= LOCATORS =================

    @FindBy(css = "div.tooltip_image1")
    private WebElement bannerIcon;

    @FindBy(id = "fileInput")
    private WebElement bannerInput;

    @FindBy(css = ".tooltip_image")
    private WebElement logoIcon;

    @FindBy(id = "fileInput1")
    private WebElement logoInput;

    @FindBy(id = "edit1")
    private WebElement about;

    @FindBy(id = "aboutid")
    private WebElement aboutInput;

    @FindBy(id = "saveAboutInfo")
    private WebElement aboutSaveBtn;

    @FindBy(id = "add_intrst")
    private WebElement areaOfInterestPlus;

    @FindBy(name = "area_of_interest[]")
    private WebElement areaOfInterestDropdown;

    @FindBy(id = "mySelect4")
    private WebElement subAreaDropdown;

    @FindBy(css = ".firebase-profile-areaofinterest-save-btn")
    private WebElement saveAreaBtn;

    @FindBy(id = "add_languages")
    private WebElement languagePlus;

    @FindBy(id = "mySelect1")
    private WebElement languageDropdown;

    @FindBy(id = "lang_submit")
    private WebElement saveLanguageBtn;

    @FindBy(id = "add_prof_sumry")
    private WebElement profSummaryPlus;

    @FindBy(id = "work_exposure")
    private WebElement profSummaryInput;

    @FindBy(id = "s2id_mySelect2")
    private WebElement profSkillLabel;

    @FindBy(css = "ul.select2-results li.select2-result-selectable")
    private List<WebElement> profSkillOptions;

    @FindBy(id = "skills_submit")
    private WebElement profSaveBtn;

    @FindBy(id = "add_pluse")
    private WebElement workExpPlus;

    @FindBy(id = "title")
    private WebElement jobTitle;

    @FindBy(id = "company")
    private WebElement company;

    @FindBy(id = "start_date")
    private WebElement startDate;

    @FindBy(id = "end_date")
    private WebElement endDate;

    @FindBy(id = "form_cl7")
    private WebElement workSaveBtn;

    @FindBy(id = "edit16")
    private WebElement toolsSection;

    @FindBy(id = "devops_tools")
    private WebElement toolsInput;

    @FindBy(id = "introduction_video")
    private WebElement introVideo;

    @FindBy(xpath = "//select[@name='social_links[key][]']")
    private WebElement socialTypeDropdown;

    @FindBy(id = "social_url")
    private WebElement socialUrl;

    @FindBy(id = "tools_submit")
    private WebElement saveToolsBtn;

    @FindBy(css = "#registrationCertificateDiv .certificate_layout")
    private WebElement myCertifications;

    @FindBy(css = ".Downloadbtnpng")
    private WebElement certificationDownloadInPng;

    @FindBy(css = ".Downloadbtnpdf")
    private WebElement certificationDownloadInPdf;

    @FindBy(css = ".fa.fa-times")
    private WebElement clickonCrossButton;

    @FindBy(css = "a[href='#Basic_info']")
    private WebElement basicInfoTab;

    @FindBy(css = ".change-pwd-link")
    private WebElement changePasswordLink;

    // ================= MAIN PROFILE METHOD =================

    public void completeYouthProfile() {

    	   // Upload Banner
        scrollIntoView(bannerIcon);
        bannerInput.sendKeys(FileUploadUtil.getRandomImagePath());

        // Upload Logo
        scrollIntoView(logoIcon);
        logoInput.sendKeys(FileUploadUtil.getRandomImagePath());

        // About
        click(about);
        wait.until(ExpectedConditions.visibilityOf(aboutInput));
        aboutInput.sendKeys("This is automated testing profile. Please ignore.");
        click(aboutSaveBtn);

        // Area of Interest
        click(areaOfInterestPlus);
        selectRandomDropdown(areaOfInterestDropdown);
        selectRandomDropdown(subAreaDropdown);
        click(saveAreaBtn);

        // Language
        click(languagePlus);
        selectRandomDropdown(languageDropdown);
        click(saveLanguageBtn);

        // Professional Summary
        professionalSummary();

        // Work Experience
        workExperience();

        // Tools
        
        tools();
        
        // Certificate Download
        
        certificationDownload();
        
        //click on Basic Info Tab
        scrollIntoView(basicInfoTab);
        scrollByPixel(0, -4000);
        
        globalWaitForClick(basicInfoTab);
        
        //Get Email from Profile
        
        getEmailFromProfile();
        
        // Change Password
        
        changePassword();
    }

    // ================= PROFESSIONAL SUMMARY =================

    public void professionalSummary() {

        click(profSummaryPlus);
        profSummaryInput.sendKeys("Automated professional summary.");

        click(profSkillLabel);

        int index = random.nextInt(profSkillOptions.size());
        profSkillOptions.get(index).click();

        click(profSaveBtn);
    }

    // ================= WORK EXPERIENCE =================

    public void workExperience() {

        click(workExpPlus);
        jobTitle.sendKeys("Software Tester");
        company.sendKeys("ABC Technologies");

        startDate.sendKeys("2020-01-01");
        endDate.sendKeys("2022-12-31");

        click(workSaveBtn);
    }

    // ===================== TOOLS =====================

public void tools() {

   

	// 
    ((JavascriptExecutor) driver)
            .executeScript("arguments[0].click();", toolsSection);

    // Wait until form becomes visible
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("devops_tools")));

    toolsInput.clear();
    toolsInput.sendKeys("Selenium, Playwright, Maven, TestNG, Java, Git, Jenkins");

    introVideo.clear();
    introVideo.sendKeys("https://www.youtube.com/watch?v=QZSlDNgi-eQ");

    new Select(socialTypeDropdown).selectByIndex(3);

    socialUrl.clear();
    socialUrl.sendKeys("https://x.com/MkumarManoj1");

    wait.until(ExpectedConditions.elementToBeClickable(saveToolsBtn)).click();

    System.out.println("Tools section completed successfully.");
    scrollByPixel(0, 700);
    
    
}

// ================= CERTIFICATION =================

public void certificationDownload() {

    scrollIntoView(myCertifications);

    myCertifications.click();

    wait.until(ExpectedConditions.elementToBeClickable(certificationDownloadInPng)).click();

    Assert.assertTrue(waitForDownload(".png", 15),
            "Certificate PNG not downloaded!");

    clickonCrossButton.click();
}


public void getEmailFromProfile() {

    
    
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    // Wait for email input to be visible
    WebElement email = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    By.id("user_email_id")));

    // Scroll into view
    ((JavascriptExecutor) driver)
            .executeScript("arguments[0].scrollIntoView(true);", email);

    // Get value from input field
    String value = email.getAttribute("value");

    System.out.println("Extracted Email: " + value);

    // Write to Excel
    writeEmailinExcel(value);

    System.out.println("Email extracted from profile and written to Excel successfully.");
}





    // ================= CHANGE PASSWORD =================

   public void changePassword() {

    // Scroll
    ((JavascriptExecutor) driver)
            .executeScript("window.scrollBy(0,4000)");

    // Click change password
    wait.until(ExpectedConditions.elementToBeClickable(changePasswordLink)).click();

    // Wait for specific modal (contains text Change Password)
    WebElement modal = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class,'modal-dialog') and .//text()[contains(.,'Change Password')]]")
            )
    );

    // Locate elements WITHOUT #
    WebElement newPass = modal.findElement(By.id("newPassword"));
    WebElement confirmPass = modal.findElement(By.id("confirmPassword"));
    WebElement updateBtn = modal.findElement(By.id("updatePasswordButton"));

    // Wait until fields are clickable
    wait.until(ExpectedConditions.elementToBeClickable(newPass));
    wait.until(ExpectedConditions.elementToBeClickable(confirmPass));

    newPass.sendKeys("Pass@123456");
    confirmPass.sendKeys("Pass@123456");

    wait.until(ExpectedConditions.elementToBeClickable(updateBtn)).click();

    // Wait for modal to disappear
    wait.until(ExpectedConditions.invisibilityOf(modal));

    // Wait for success modal
    WebElement successModal = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class,'modal-dialog') and contains(.,'successfully changed your password')]")
            )
    );

    // Click Login button inside success modal
    successModal.findElement(By.xpath(".//button[contains(text(),'Login')]")).click();
}


 
   
    // ================= REUSABLE METHODS =================

    private void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    private void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void scrollByPixel(int x, int y) {
        ((JavascriptExecutor) driver)
                .executeScript("window.scrollBy(arguments[0],arguments[1])", x, y);
    }

    private void uploadFile(WebElement input, String filePath) {
        input.sendKeys(filePath);
    }

    private void selectRandomDropdown(WebElement element) {
        Select select = new Select(element);
        List<WebElement> options = select.getOptions();
        if (options.size() > 1) {
            select.selectByIndex(random.nextInt(options.size() - 1) + 1);
        }
    }
}