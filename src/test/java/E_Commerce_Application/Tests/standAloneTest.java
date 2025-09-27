package E_Commerce_Application.Tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import E_Commerce_Application.TestComponents.BaseTest;
import E_Commerce_Application.pageObjects.cartPage;
import E_Commerce_Application.pageObjects.checkOutPage;
import E_Commerce_Application.pageObjects.confirmationPage;
import E_Commerce_Application.pageObjects.ordersPage;
import E_Commerce_Application.pageObjects.productCatalogue;

public class standAloneTest extends BaseTest {

	//String productName = "ZARA COAT 3";
	//String emailId = "shanihaashmi@gmail.com";
	//String pwd =  "Ashmi@123";
	String countryName = "india";
	String expectedConfirmationMsg = "THANKYOU FOR THE ORDER.";
	
       @Test(dataProvider="getLoginData", groups= {"Purchase"})
       public void submitOrder(HashMap<String, String> input) throws IOException, InterruptedException {
		productCatalogue productCatalogue = landingPage.loginApplication(input.get("emailId"), input.get("pwd"));
		productCatalogue.getproductsList();
		productCatalogue.addproductToCart(input.get("productName"));
		cartPage cartPage = productCatalogue.navigateToCartPage();
	    Boolean match = cartPage.checkCartProducts(input.get("productName"));
	    Assert.assertTrue(match);
	    checkOutPage checkOutPage = cartPage.clickCheckOutButton();
	    checkOutPage.selectCountry(countryName);
	    confirmationPage confirmationPage = checkOutPage.clickSubmitButton();
	    String confirmMessage = confirmationPage.getConfirmationMsg();
	    Assert.assertTrue(confirmMessage.equalsIgnoreCase(expectedConfirmationMsg));
       }
       
       @Test(dataProvider="getLoginData", dependsOnMethods= {"submitOrder"})
       public void checkOrderProducts(HashMap<String, String> input) {
    		productCatalogue productCatalogue = landingPage.loginApplication(input.get("emailId"), input.get("pwd"));
    		ordersPage orderPage = productCatalogue.navigateToOrdersPage();
    		Assert.assertTrue(orderPage.checkOrderedProducts(input.get("productName")));
       }
       
       @DataProvider
       public Object[][] getLoginData() throws IOException {
    	   List<HashMap<String, String>> data = getJsonToMapData(System.getProperty("user.dir") + "//src//test//java//E_Commerce_Application//Data//purchaseOrder.json");
    	   return new Object[][] {{data.get(0)}, {data.get(1)}};
       }
       
       /* HashMap<String, String> map = new HashMap<String, String>();
	   map.put("emailId", "shanihaashmi@gmail.com");
	   map.put("pwd", "Ashmi@123");
	   map.put("productName","ZARA COAT 3");
	   
	   HashMap<String, String> map1 = new HashMap<String, String>();
	   map1.put("emailId", "jeevan12@yopmail.com");
	   map1.put("pwd", "Iamstu@#26");
	   map1.put("productName","ADIDAS ORIGINAL");*/
}
