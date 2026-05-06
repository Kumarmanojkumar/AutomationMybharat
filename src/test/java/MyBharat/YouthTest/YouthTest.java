package MyBharat.YouthTest;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentReporter;

import MyBharat.BaseTest.BaseTest;
import MyBharat.PageObjects.EmailMobOTPVerification;
import MyBharat.PageObjects.LandingPage;
import MyBharat.PageObjects.YouthCVBuilder;
import MyBharat.PageObjects.YouthForgotPassword;
import MyBharat.PageObjects.YouthLogin;
import MyBharat.PageObjects.YouthProfilePage;
import MyBharat.PageObjects.YouthRegistration;
import MyBharat.PageObjects.YouthVo;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class YouthTest extends BaseTest {

	@Test(enabled = true, priority = 1)
	public void openLandingPage() {

		test = extentreport.createTest("Open Landing Page");

		try {

			LandingPage landingPage = new LandingPage(driver);
			landingPage.openApplication();

			String actualTitle = driver.getTitle();

			Assert.assertEquals(actualTitle, "Home | MYBharat", "Landing Page Title Mismatch");

			test.pass("Landing Page Opened Successfully");

		} catch (Exception e) {

			test.fail("Landing Page Failed");
			test.fail(e);
			Assert.fail(e.getMessage());
		}
	}

	// ============================================================//

	@Test(priority = 2, dependsOnMethods = "openLandingPage")
	public void verifyOTP() {

		test = extentreport.createTest("Verify OTP");

		try {

			EmailMobOTPVerification verifyOTP = new EmailMobOTPVerification(driver);
			verifyOTP.registerAndVerifyOTP();

			String actualTitle = driver.getTitle();

			Assert.assertEquals(actualTitle, "Youth Registration | MYBharat", "OTP Verification Failed");

			test.pass("OTP Verified Successfully");

		} catch (Exception e) {

			test.fail("OTP Verification Failed");
			test.fail(e);
			Assert.fail(e.getMessage());
		}
	}

	// ========================== Youth Complete Registration Form
	// ==================================//

	@Test(priority = 3, dependsOnMethods = "verifyOTP")
	public void fillRegistrationForm() {

		test = extentreport.createTest("Fill Registration Form");

		try {

			YouthRegistration registration = new YouthRegistration(driver);
			registration.fillRegistrationForm();

			test.pass("Registration Form Submitted Successfully");

		} catch (Exception e) {

			test.fail("Registration Failed");
			test.fail(e);
			Assert.fail(e.getMessage());
		}

	}

	// ======================= Complete Youth Profile Page
	// =====================================//

	@Test(priority = 4, dependsOnMethods = "fillRegistrationForm")
	public void completeProfile() {

		test = extentreport.createTest("Complete Youth Profile");

		try {

			YouthProfilePage profile = new YouthProfilePage(driver);
			profile.completeYouthProfile();

			test.pass("Profile Completed Successfully");

		} catch (Exception e) {

			test.fail("Profile Completion Failed");
			test.fail(e);
			Assert.fail(e.getMessage());
		}
	}

	// ========================= Forgot Password
	// ===================================//

	@Test(priority = 5, dependsOnMethods = "fillRegistrationForm")
	public void youthForGotPassword()

	{
		test = extentreport.createTest("Forgot Password");

		YouthForgotPassword yFP = new YouthForgotPassword(driver);
		yFP.forgetPassword();

		test.pass("Forgot Password Completed");
	}

	// ======================== CV Builder ====================================//

	@Test(priority = 6, dependsOnMethods = "completeProfile")
	public void youthLoginandCvBuilder() {

		test = extentreport.createTest("CV Builder");

		YouthLogin yLogin = new YouthLogin(driver);
		yLogin.loginanyYouth();

		Assert.assertEquals(driver.getTitle(), "Youth Public Profile | MY Bharat");

		test.pass("Youth Login Successful");

		YouthCVBuilder cvBuilder = new YouthCVBuilder(driver);
		cvBuilder.createCVBuilder();

		test.pass("CV Download Successful");
	}

	// ========================== Apply on VO ==================================//

	@Test(priority = 7, dependsOnMethods = "youthLoginandCvBuilder")
	public void volunteerForBharat() {

		test = extentreport.createTest("Volunteer For Bharat");

		YouthVo clickonVo = new YouthVo(driver);
		clickonVo.openVolunteerForBharat();

		test.pass("Volunteer For Bharat Opened Successfully");
	}

}
