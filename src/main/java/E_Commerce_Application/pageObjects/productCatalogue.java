package E_Commerce_Application.pageObjects;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import E_Commerce_Application.AbstractComponents.abstractComponent;

public class productCatalogue extends abstractComponent {
	
	WebDriver driver;
	
	public productCatalogue(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css=".mb-3")
	List<WebElement> products;
	
	@FindBy(css=".ng-animating")
	WebElement spinner;
	
	By productsBy = By.cssSelector(".mb-3");
	By addTocart = By.cssSelector(".card-body button:last-of-type");
	By toastMsg = By.cssSelector("#toast-container");
	By results = By.cssSelector(".ta-results");
	
	public List<WebElement> getproductsList() {
		waitForElementToAppear(productsBy);
		return products;
	}
	
	public WebElement getProductByName(String productName) {
		 WebElement prod = getproductsList().stream().filter(product->
		 product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		 return prod;
	}
	
	public void addproductToCart(String productName) {
		WebElement prod = getProductByName(productName);
		prod.findElement(addTocart).click();
		waitForElementToAppear(toastMsg);
		waitForElementToDisappear(spinner);
	}

}
