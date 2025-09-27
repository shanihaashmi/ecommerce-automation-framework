package E_Commerce_Application.pageObjects;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class cartPage {
	
	WebDriver driver;
	
	public cartPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css=".totalRow button")
	WebElement checkOutButton;
	
	@FindBy(css=".cartSection h3")
	List<WebElement> cartProducts;
	
	public boolean checkCartProducts(String productName) {
	    Boolean match =  cartProducts.stream().anyMatch(cartProduct-> cartProduct.getText().equalsIgnoreCase(productName));
	    return match;
	}
	
	public checkOutPage clickCheckOutButton() {
	    checkOutButton.click();
	    return new checkOutPage(driver);
	}

}
