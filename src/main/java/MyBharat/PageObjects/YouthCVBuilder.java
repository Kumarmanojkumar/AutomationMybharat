package MyBharat.PageObjects;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import MyBharat.AbstractComponents.AbstractComponents;

public class YouthCVBuilder extends AbstractComponents {

    WebDriver driver;
    WebDriverWait wait;

    // Locators
    @FindBy(xpath = "//a[@class='text-indent-icons cvbuilder_anch']")
    WebElement clickCVBuilderLeftSideMenu;

    @FindBy(xpath = "//img[@class='aspect-square size-full object-cover']")
    WebElement cvLogo;

    @FindBy(css = ".relative.flex.shrink-0.overflow-hidden.rounded-full.size-14.bg-secondary")
    WebElement uploadLogoInCV;

    @FindBy(id = "basics.headline")
    WebElement inputResumeTitle;

    @FindBy(css = "input[type='number']")
    WebElement inputNumber;

    @FindBy(id = "basics.logoFlag")
    WebElement showMYBharatLogoOnCV;

    @FindBy(xpath = "(//div[contains(@class,'custom-toolbar-xs')]//button)[6]")
    WebElement saveCV;

    @FindBy(xpath = "(//div[contains(@class,'custom-toolbar-xs')]//button)[7]")
    WebElement downloadCV;

    @FindBy(xpath = "(//input[@type='file'])[2]")
    WebElement fileUploadInput;

    public YouthCVBuilder(WebDriver driver) {
        super(driver);
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(driver, this);
    }

    public void createCVBuilder() {

        // Click Left Menu
        wait.until(ExpectedConditions.elementToBeClickable(clickCVBuilderLeftSideMenu)).click();

        // Wait until URL contains cv
        wait.until(ExpectedConditions.urlContains("cv.mybharat.gov.in"));

        // Wait page load
        wait.until(ExpectedConditions.visibilityOf(uploadLogoInCV));

        // Upload Logo
        
        String imagePath = System.getProperty("user.dir")
                + "\\UploadImages\\JPG15.jpg";

        fileUploadInput.sendKeys(imagePath);

        // Fill details
        
        inputResumeTitle.clear();
        inputResumeTitle.sendKeys("This is only for Testing");

        inputNumber.clear();
        inputNumber.sendKeys("8956326985");

        // Scroll and click MY Bharat logo button
        
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", showMYBharatLogoOnCV);

        wait.until(ExpectedConditions.elementToBeClickable(showMYBharatLogoOnCV)).click();

        // Scroll to Save button
        
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", saveCV);

        wait.until(ExpectedConditions.elementToBeClickable(saveCV)).click();

        // Wait few seconds for save process
        
        wait.until(ExpectedConditions.elementToBeClickable(downloadCV));

        // Click download
        
        downloadCV.click();

        System.out.println("Download triggered successfully.");
    }
}
