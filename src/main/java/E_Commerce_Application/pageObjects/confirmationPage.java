package E_Commerce_Application.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class confirmationPage {
	
	WebDriver driver;
	
	public confirmationPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css=".hero-primary")
	WebElement placeOrderBtn;
	
	public String getConfirmationMsg() {
	    String confirmMessage = placeOrderBtn.getText();
	    return confirmMessage;
	}

}
