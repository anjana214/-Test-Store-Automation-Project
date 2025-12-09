package teststore_pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TS_LoginPage {
	WebDriver driver;

	@FindBy(name="loginname") WebElement logName;
	@FindBy(name="password") WebElement pswd;
	@FindBy(xpath= "//*[@id=\"loginFrm\"]/fieldset/button") WebElement loginBtn;


	public TS_LoginPage (WebDriver driver) {
		PageFactory.initElements( driver,this); 	
	}
	public void setValues(String Loginname, String Password) {
		logName.sendKeys(Loginname);
		pswd.sendKeys(Password);
	}
	public void clickLoginBtn() {
		loginBtn.click();
	}
}
