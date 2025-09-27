package E_Commerce_Application.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import E_Commerce_Application.AbstractComponents.abstractComponent;

public class ordersPage extends abstractComponent {
	
	WebDriver driver;
	
	public ordersPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
	}
	
	@FindBy(css="tr td:nth-child(3)")
	List<WebElement> orderedProducts;
	
	public boolean checkOrderedProducts(String productName) {
	    Boolean match =  orderedProducts.stream().anyMatch(cartProduct-> cartProduct.getText().equalsIgnoreCase(productName));
	    return match;
	}

}
