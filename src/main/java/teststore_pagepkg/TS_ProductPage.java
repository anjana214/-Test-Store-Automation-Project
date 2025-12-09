package teststore_pagepkg;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class TS_ProductPage {
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"categorymenu\"]/nav/ul/li[4]/a") WebElement skincareMenu;
	@FindBy(xpath="//*[@id=\"maincontainer\"]/div/div/div/div/ul/li[2]/a/img") WebElement faceMenu;
	@FindBy(className="prdocutname") List<WebElement>productsName;
	@FindBy(className="oneprice") List<WebElement>productsPrice;
	@FindBy(xpath="//*[@id=\"maincontainer\"]/div/div/div/div/div[3]/div[2]/div[2]/a/img") WebElement pdt;

	public TS_ProductPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}


	public void clickSkincare() {
		skincareMenu.click();
	}
	public void clickFace() {
		faceMenu.click();
	}
	public void getProducts() {
		for(WebElement items:productsName) {
			System.out.println(items.getText());
		}
	}
	public void clickPdt()
	{
		pdt.click();
	}
}
