package teststore_pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TS_CheckoutPage {
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"product\"]/fieldset/div[4]/ul/li/a") WebElement cartBtn;
	@FindBy(id="cart_checkout1") WebElement checkoutBtn;
	@FindBy(id="checkout_btn") WebElement confirmBtn;
	@FindBy(xpath="//span[@class='maintext']") WebElement orderSuccess;


	public TS_CheckoutPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public void clickCart() {
		cartBtn.click();
	}
	public void clickCheckout() {
		checkoutBtn.click();
	}
	public void clickConfirmOrder() {
		confirmBtn.click();
	}

	public String getOrderSuccessMessage() {

		String message = null;
		if (message == null) {
			driver.switchTo().defaultContent();
			try {
				WebElement msg = driver.findElement(By.xpath("//span[@class='maintext']"));
				message = msg.getText();
				System.out.println("Success message found on main page: " + message);
			}
			catch (Exception e) {
				System.out.println("SUCCESS MESSAGE NOT FOUND ANYWHERE.");
			}
		}

		driver.switchTo().defaultContent();
		return message;
	}
}
