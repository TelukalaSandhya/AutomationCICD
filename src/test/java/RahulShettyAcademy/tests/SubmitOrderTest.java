package RahulShettyAcademy.tests;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import RahulShettyAcademy.TestComponents.BaseTest;
import RahulShettyAcademy.pageObjects.CartPage;
import RahulShettyAcademy.pageObjects.CheckoutPage;
import RahulShettyAcademy.pageObjects.ConfirmationPage;
import RahulShettyAcademy.pageObjects.LandingPage;
import RahulShettyAcademy.pageObjects.OrderPage;
import RahulShettyAcademy.pageObjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest{

	String productName="ZARA COAT 3";
	
	@Test(dataProvider="getData", groups= {"Purchase"}) 
	public void submitOrder(HashMap<String,String> input) throws IOException, InterruptedException {
		
		
		ProductCatalogue productCatalogue=landingPage.loginApplication(input.get("email"), input.get("password"));
		List<WebElement> products=productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("productName"));
		CartPage cartPage=productCatalogue.goToCartPage();

		Boolean match=cartPage.VerifyProductDisplay(input.get("productName"));
		Assert.assertTrue(match);
		
		JavascriptExecutor js= (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		CheckoutPage checkoutPage=cartPage.goToCheckout();
		
		checkoutPage.selectCountry("india");
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		ConfirmationPage confirmationPage=checkoutPage.submitorder();
		
		String confirmMessage =confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

	}
	
	@Test(dependsOnMethods= {"submitOrder"})
	public void OrderHistoryTest() {
		
		ProductCatalogue productCatalogue=landingPage.loginApplication("Telukala@gmail.com", "Axgh@9876");
		OrderPage orderPage=productCatalogue.goToOrdersPage();
		Assert.assertTrue(orderPage.VerifyOrderDisplay(productName));
	}
	
	
	@DataProvider
	public Object[][] getData() throws IOException
	{		
		List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//RahulShettyAcademy//data//PurchaseOrder.json");
		return new Object[][]
				{{data.get(0)},
				{data.get(1)}};
	}
	
//	HashMap<String,String> map=new HashMap<String,String>();
//	map.put("email", "Telukala@gmail.com");
//	map.put("password","Axgh@9876");
//	map.put("productName", "ZARA COAT 3");
//	
//	HashMap<String,String> map1=new HashMap<String,String>();
//	map1.put("email", "Marine@gmail.com");
//	map1.put("password","Axgh$9876");
//	map1.put("productName", "ADIDAS ORIGINAL");
}


