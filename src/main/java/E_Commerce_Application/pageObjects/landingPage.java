package E_Commerce_Application.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import E_Commerce_Application.AbstractComponents.abstractComponent;

public class landingPage extends abstractComponent {
	
	WebDriver driver;
	
	public landingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="userEmail")
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement userPassword;
	
	@FindBy(id="login")
	WebElement submit;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMsg;
	
	
	public void navigateToLoginPage() {
		driver.get("https://rahulshettyacademy.com/client");
	}
	
	public String getErrorMessage() {
		waitForWebElementToAppear(errorMsg);
		return errorMsg.getText();
	}
	
	public productCatalogue loginApplication(String emailId, String pwd) {
		userEmail.sendKeys(emailId);
		userPassword.sendKeys(pwd);
		submit.click();
		return new productCatalogue(driver);
	}
}
