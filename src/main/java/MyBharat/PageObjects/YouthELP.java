package MyBharat.PageObjects;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.github.javafaker.Faker;

import MyBharat.AbstractComponents.AbstractComponents;


public class YouthELP extends AbstractComponents {

    WebDriver driver;
    WebDriverWait wait;
    Faker faker;

    // =========================
    // Page Factory Locators
    // =========================

    @FindBy(css = "li.list-group-item a.text-indent-icons")
    private WebElement clickELPSideMenu;

    @FindBy(name = "filter-state")
    private WebElement selectState;

    @FindBy(css = "div.filter-content-search > img")
    private WebElement clickSearchButton;

    @FindBy(name = "filter-taskName")
    private WebElement taskNameInput;

    // =========================
    // Constructor
    // =========================

    public YouthELP(WebDriver driver) {
        super(driver);
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.faker = new Faker();
        PageFactory.initElements(driver, this);
    }

    // =========================
    // ELP Apply Method
    // =========================

    public void elpApply() {

        // Click Side Menu
        wait.until(ExpectedConditions.elementToBeClickable(clickELPSideMenu)).click();

        // Wait until dropdown is visible
        wait.until(ExpectedConditions.visibilityOf(selectState));

        // Select random state (if available)
        Select select = new Select(selectState);
        select.selectByIndex(0);

        // Generate Dynamic Task Name using Faker
        String dynamicTaskName = faker.educator().course() + " 2026";

        // Enter Task Name
        taskNameInput.clear();
        taskNameInput.sendKeys(dynamicTaskName);

        // Click Search
        wait.until(ExpectedConditions.elementToBeClickable(clickSearchButton)).click();

        // Wait until results appear
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                org.openqa.selenium.By.xpath("//*[contains(text(),'" + dynamicTaskName + "')]")));

        System.out.println("ELP Applied Successfully for: " + dynamicTaskName);
    }

    // =========================
    // Aadhaar Verification Placeholder
    // =========================

    public void aadhaarVerification() {

        String randomAadhaar = faker.number().digits(12);
        System.out.println("Generated Aadhaar: " + randomAadhaar);

        // Add Aadhaar verification steps here

    }
}
