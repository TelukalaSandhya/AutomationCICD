package RahulShettyAcademy.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import RahulShettyAcademy.TestComponents.BaseTest;
import RahulShettyAcademy.pageObjects.CartPage;
import RahulShettyAcademy.pageObjects.CheckoutPage;
import RahulShettyAcademy.pageObjects.ConfirmationPage;
import RahulShettyAcademy.pageObjects.LandingPage;
import RahulShettyAcademy.pageObjects.ProductCatalogue;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImpl extends BaseTest{

	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public ConfirmationPage confirmationPage;
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException
	{
		landingPage=launchApplication();
	}
	
	@Given("^Logged in with username (.+) and password (.+)$")
	public void logged_in_with_username_and_password(String username, String password) {
		productCatalogue=landingPage.loginApplication(username, password);
		
	}
	
	@When("^I add product (.+) to Cart$")
	public void I_add_product_to_cart(String productName) {
		List<WebElement> products=productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		
	}
	
	@When("^Checkout (.+) and submit the order$")
	public void Checkout_Product_And_Submit_Order(String productName) throws InterruptedException {
		CartPage cartPage=productCatalogue.goToCartPage();

		Boolean match=cartPage.VerifyProductDisplay(productName);
		Assert.assertTrue(match);
		
		JavascriptExecutor js= (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		CheckoutPage checkoutPage=cartPage.goToCheckout();
		
		checkoutPage.selectCountry("india");
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		confirmationPage=checkoutPage.submitorder();
		
	}
	

    @Then("{string} message is displayed on ConfirmationPage")
    public void message_displayed_on_confirmationpage(String string) {
    	String confirmMessage =confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase(string));

    }
    
    @Then("{string} message is displayed")
    public void message_displayed_on_Login_screen(String string) {
    	
    	Assert.assertEquals(string, landingPage.getErrorMessage());
    }
    
}
