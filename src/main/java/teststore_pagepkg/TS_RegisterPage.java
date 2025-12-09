package teststore_pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class TS_RegisterPage  {
	WebDriver driver;
	@FindBy(xpath ="//*[@id=\"customer_menu_top\"]/li/a")    WebElement regLink;
	@FindBy(xpath ="//*[@id=\"accountFrm\"]/fieldset/button")    WebElement continueBtn1;
	@FindBy(name ="firstname")    WebElement fName;
	@FindBy(name ="lastname")    WebElement lName;
	@FindBy(name ="email")    WebElement eml;
	@FindBy(name ="address_1")    WebElement adrs;
	@FindBy(name ="city")    WebElement cty;
	@FindBy(name ="postcode")    WebElement pcode;
	@FindBy(name="loginname") WebElement logName;
	@FindBy(name="password") WebElement pwd;
	@FindBy(name="confirm") WebElement cpwd;
	@FindBy(id ="AccountFrm_agree")    WebElement agree;
	@FindBy(xpath="//*[@id=\"AccountFrm\"]/div[5]/div/div/button") WebElement BtnContinue2;


	public TS_RegisterPage (WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this); 
	}


	public void clickRegLink() {
		regLink.click();
	}
	public void clickContinue() {
		continueBtn1.click();
	}

	public void fillform(String firstName,String lastName, String email, String address, String city,
			String postcode, String loginName, String password, String confirmpassword) {
		fName.sendKeys(firstName);
		lName.sendKeys(lastName);
		eml.sendKeys(email);
		adrs.sendKeys(address);
		cty.sendKeys(city);
		pcode.sendKeys(postcode);
		logName.sendKeys(loginName);
		pwd.sendKeys( password);
		cpwd.sendKeys(confirmpassword);
	}
	public void verifyDropdown() {

		Select dropdown1=new Select(driver.findElement(By.name("country_id")));
		dropdown1.selectByValue("99");

		Select dropdown2=new Select(driver.findElement(By.name("zone_id")));
		dropdown2.selectByVisibleText("Kerala");
	}
	public void tickagree() {
		agree.click();
	}
	public void continueClick() {
		BtnContinue2.click();
	}
}
