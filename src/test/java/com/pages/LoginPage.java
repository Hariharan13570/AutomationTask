package com.pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.base.TestBase;

public class LoginPage extends TestBase {

	@FindBy(xpath = "//span[role()='button'")
	private WebElement btnClickPopup;

	@FindBy(xpath = "//input[@class='xkp9Hl ZvCKfk']")
	private WebElement txtEmailAddress;

	@FindBy(xpath = "//button[text()='Request OTP']")
	private WebElement btnRequestOtp;

	@FindBy(xpath = "//input[@class='xkp9Hl sMRcDF']")
	private WebElement txtOtp;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement btnVerifyOtp;

	public LoginPage() {
		PageFactory.initElements(driver, this);
	}

	public void waitForElement(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	public void enterEmail(String number) {

		txtEmailAddress.sendKeys(number);
	}

	public void clickRequestOtp() {
		btnRequestOtp.click();
	}

	public void enterOtp(String otp) {
		waitForElement(txtOtp);
		txtOtp.sendKeys(otp);
	}

	public void clickVerifyOtp() {
		btnVerifyOtp.click();
		waitForElement(txtOtp);
	}
}