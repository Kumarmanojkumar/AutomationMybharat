package MyBharat.PageObjects;



import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

public class YouthVo {

    WebDriver driver;
    WebDriverWait wait;

    public YouthVo(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(driver, this);
    }

    // ---------------------- Locators ----------------------
    
    
    @FindBy(id = "mlogo")   
    WebElement profileMLogo;


    @FindBy(xpath = "//a[@class='text-indent-icons'][normalize-space()='Volunteer for Bharat']")
    WebElement volunteerMenuLink;

    @FindBy(name = "filter-country")
    WebElement countryDropdownFilter;

    @FindBy(xpath = "//div[@class='filter-content-search']")
    WebElement searchIcon;

    @FindBy(xpath = "(//button[@id='elp_edit'])[2]")
    WebElement applyButton;

    @FindBy(id = "profile-tab")
    WebElement imageByYouthButton;

    @FindBy(id = "upload-tab")
    WebElement addImageForEvent;

    @FindBy(id = "image-upload")
    WebElement browse;

    @FindBy(id = "gallery_publish_btn")
    WebElement sendForApprovalButton;

    @FindBy(id = "image_upload_error")
    WebElement imageUploadError;

    @FindBy(css = "span[id='0']")
    List<WebElement> deleteImageButtons;

    // ---------------------- Main Flow ----------------------

   public void openVolunteerForBharat() {
	   try {
		Thread.sleep(3000);
	   } catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	   }
	   WebElement element = wait.until(
   	        ExpectedConditions.visibilityOf(profileMLogo));

   	Actions actions = new Actions(driver);
   	actions.moveToElement(element).perform();

   	// Now click submenu
   	wait.until(ExpectedConditions
   	        .elementToBeClickable(By.xpath("(//a[@id='publicprofile'])[1]")))
   	        .click();


    wait.until(ExpectedConditions.elementToBeClickable(volunteerMenuLink)).click();

    publicPageFilterinVO();

    clickEventByName("Jai Shivaji");

    // Wait for event detail page to load
    wait.until(ExpectedConditions.urlContains("events_detail"));

    By applyButtonLocator = By.xpath("//button[contains(@id,'elp_edit')]");

    WebElement applyBtn = wait.until(ExpectedConditions
            .elementToBeClickable(applyButtonLocator));

    ((JavascriptExecutor) driver)
            .executeScript("arguments[0].scrollIntoView({block:'center'});", applyBtn);

    applyBtn.click();

    uploadImages();

    handleImageValidation();
}


    // ---------------------- Filter ----------------------

    public void publicPageFilterinVO() {
    	
    	 	
    	

        wait.until(ExpectedConditions.visibilityOf(countryDropdownFilter));

        Select select = new Select(countryDropdownFilter);
        select.selectByIndex(0);

        wait.until(ExpectedConditions.elementToBeClickable(searchIcon)).click();

		/*
		 * wait.until(ExpectedConditions
		 * .visibilityOfElementLocated(By.cssSelector("span.mdt_b1")));
		 */
    }

    // ---------------------- Click Event Dynamically by Name ----------------------

public void clickEventByName(String eventName) {

	// Create dynamic XPath to locate event link based on event name (case-insensitive)
	String dynamicXpath =
	        "//a[.//span[contains(@class,'mdt_b1') and " +   // Find <a> tag that contains a <span> with class 'mdt_b1'
	        "contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'" 
	        + eventName.toLowerCase() + "')]]";              // Convert text to lowercase and match with provided eventName (case-insensitive)

	// Create By locator using the dynamic XPath
	By eventLocator = By.xpath(dynamicXpath);

	// Wait until the event element becomes clickable (explicit wait)
	WebElement event = wait.until(
	        ExpectedConditions.elementToBeClickable(eventLocator));

	// Scroll the element into the center of the screen using JavaScript
	((JavascriptExecutor) driver)
	        .executeScript("arguments[0].scrollIntoView({block:'center'});", event);

	// Click on the event element
	event.click();

}



    // ---------------------- Upload Images ----------------------

public void uploadImages() {

    // Wait and click Profile tab
    wait.until(ExpectedConditions.elementToBeClickable(imageByYouthButton)).click();

    // Wait and click Upload tab
    wait.until(ExpectedConditions.elementToBeClickable(addImageForEvent)).click();

    String imagePath = System.getProperty("user.dir")
            + "\\UploadImages\\JPG15.jpg";

    // Wait until file input is present
    wait.until(ExpectedConditions.presenceOfElementLocated(By.id("image-upload")));

    // Upload 11 images
    for (int i = 0; i < 11; i++) {
        browse.sendKeys(imagePath);
    }

    // Wait until publish button is present
    WebElement publishBtn = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.id("gallery_publish_btn")));

    // Scroll to CENTER (important for sticky header issue)
    ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({block:'center'});", publishBtn);

    // Small wait to allow UI to stabilize
    wait.until(ExpectedConditions.elementToBeClickable(publishBtn));

    // Use JS click to avoid header interception
    ((JavascriptExecutor) driver).executeScript(
            "arguments[0].click();", publishBtn);

    System.out.println("Clicked Send For Approval button successfully.");
}


    // ---------------------- Handle Validation ----------------------

   public void handleImageValidation() {

    try {
        wait.until(ExpectedConditions.visibilityOf(imageUploadError));

        System.out.println("Image limit exceeded. Removing extra images...");

        while (imageUploadError.isDisplayed()) {

            List<WebElement> deleteButtons =
                    driver.findElements(By.cssSelector("span[id='0']"));

            if (deleteButtons.size() == 0) break;

            WebElement lastDelete =
                    deleteButtons.get(deleteButtons.size() - 1);

            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({block:'center'});", lastDelete);

            lastDelete.click();

            // Wait until error disappears
            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    By.id("image_upload_error")));
        }

        // Locate button again (fresh reference)
        By publishLocator = By.id("gallery_publish_btn");

        WebElement publishBtn = wait.until(
                ExpectedConditions.elementToBeClickable(publishLocator));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", publishBtn);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", publishBtn);

        System.out.println("Re-clicked Send For Approval successfully.");

    } catch (TimeoutException e) {
        System.out.println("No validation error appeared.");
    }
}

}
