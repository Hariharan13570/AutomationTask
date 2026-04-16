package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.TestBase;

public class ProductPage extends TestBase {

	@FindBy(xpath = "(//div[@class='jIjQ8S'])[1]")
	private WebElement firstProduct;

	@FindBy(xpath = "//div[text()='Buy with EMI']")
	private WebElement clickBuyWithEmi;

	public ProductPage() {
		PageFactory.initElements(driver, this);
	}

	public void selectProduct() {
		firstProduct.click();
	}

	public void clickBuyEmi() {

		clickBuyWithEmi.click();
	}

}