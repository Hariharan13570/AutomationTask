package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.TestBase;

public class HomePage extends TestBase {

	@FindBy(name = "q")
	private WebElement searchBox;

	public HomePage() {
		PageFactory.initElements(driver, this);
	}

	public void searchProduct(String product) {
		searchBox.sendKeys(product);
		searchBox.submit();
	}
}