package com.tests;

import java.util.Set;

import org.testng.annotations.Test;

import com.base.TestBase;
import com.pages.CartPage;
import com.pages.HomePage;
import com.pages.LoginPage;
import com.pages.ProductPage;

public class FlipkartTest extends TestBase {

	@Test
	public void testFlipkartFlow() throws InterruptedException {

		setUp();

		LoginPage login = new LoginPage();

		login.enterEmail("saravana15689911@gmail.com");
		login.clickRequestOtp();

		Thread.sleep(15000);

		HomePage home = new HomePage();
		home.searchProduct("iPhone");

		Thread.sleep(3000);

		ProductPage product = new ProductPage();
		product.selectProduct();

		Thread.sleep(3000);

		Set<String> windows = driver.getWindowHandles();
		for (String win : windows) {
			driver.switchTo().window(win);
		}

	
		product.clickBuyEmi();

		Thread.sleep(3000);

		CartPage cart = new CartPage();
		cart.clickPlaceOrder();

		Thread.sleep(3000);
		tearDown();
	}
}
