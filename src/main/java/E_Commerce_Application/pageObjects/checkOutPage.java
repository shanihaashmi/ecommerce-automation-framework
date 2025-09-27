package E_Commerce_Application.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import E_Commerce_Application.AbstractComponents.abstractComponent;

public class checkOutPage extends abstractComponent {
	
	WebDriver driver;
	
	public checkOutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css=".action__submit")
	WebElement submit;
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement selectBtn;
	
	@FindBy(xpath="(//button[contains(@class,'ta-item')])[2]")
	WebElement selectCountry;
	
	By results = By.cssSelector(".ta-results");
	
	
	public void selectCountry(String countryName) {
		Actions a = new Actions(driver);
	    a.sendKeys(selectBtn, countryName).build().perform();
	    waitForElementToAppear(results);
	    selectCountry.click();
	}
	
	public confirmationPage clickSubmitButton() {
		 submit.click();
		 return new confirmationPage(driver);
	}
	
}
