package E_Commerce_Application.Tests;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.Test;
import E_Commerce_Application.TestComponents.BaseTest;
import E_Commerce_Application.TestComponents.Retry;

public class errorValidation extends BaseTest {
	
	@Test(groups= {"ErrorValidation"}, retryAnalyzer=Retry.class)
	public void incorrectPasswordError() throws IOException {
		String emailId = "shanihaashmi@gmail.com";
		String pwd =  "Test@123";
	    landingPage.loginApplication(emailId, pwd);
		String expectedMsg = landingPage.getErrorMessage();
		Assert.assertEquals("Incorrect email or password.", expectedMsg);
	}
	
	@Test
	public void incorrectUserNameError() throws IOException {
		String emailId = "tester123@gmail.com";
		String pwd =  "Ashmi@123";
	    landingPage.loginApplication(emailId, pwd);
		String expectedMsg = landingPage.getErrorMessage();
		Assert.assertEquals("Incorrect email or password.", expectedMsg);
	}

}
