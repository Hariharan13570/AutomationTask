package com.pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.base.TestBase;

public class CartPage extends TestBase {

	@FindBy(xpath = "//div[text()='Continue with EMI ']")
	private WebElement placeOrder;

	public CartPage() {
		PageFactory.initElements(driver, this);
	}

	public void waitForElement(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	public void clickPlaceOrder() {
		waitForElement(placeOrder);
		placeOrder.click();
	}
}