package learnTestNG.tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.TestComponents.BaseTest;
import learnTestNG.pageobject.CartPage;
import learnTestNG.pageobject.ProductCatalogue;

public class ErrorValidation extends BaseTest{
	
	@Test(groups = {"Error Handling"})
	public void LoginErrorValidation() throws IOException {
		String productName = "ZARA COAT 3";
		String countryName = "India";
		ProductCatalogue prodcatalogue = landingpage.loginPage("qasurya@gmail.com", "Qw123$");
		Assert.assertEquals("Incorrect email or password.", landingpage.getErrorMessage());
		}
	
	@Test
	public void ProductErrorValidation() throws IOException, InterruptedException {
		String productName = "ZARA COAT 3";
		ProductCatalogue prodcatalogue = landingpage.loginPage("qasurya@gmail.com", "Qwerty123$");
		prodcatalogue.productsList();
		prodcatalogue.addProductToCart(productName);
		CartPage cartpage = prodcatalogue.goToCartPage();
		cartpage.listOfCartProducts();
		boolean match = cartpage.verifyItemMatch("ZARA COAT 33");
		Assert.assertFalse(match);
	}
}
	