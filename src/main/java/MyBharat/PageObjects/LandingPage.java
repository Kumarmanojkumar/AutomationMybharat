package MyBharat.PageObjects;

import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebDriver;

import MyBharat.AbstractComponents.AbstractComponents;

public class LandingPage extends AbstractComponents {
	


    public LandingPage(WebDriver driver) {
    	super(driver);
       
		/* this.driver = driver; */
        PageFactory.initElements(driver, this);
    }

    // Open URL from properties file
    public void openApplication() {
        driver.get(getProperty("environment"));
    }
}
