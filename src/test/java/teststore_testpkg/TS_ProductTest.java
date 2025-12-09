package teststore_testpkg;

import org.testng.annotations.Test;

import teststore_basepkg.TS_BaseClass;
import teststore_pagepkg.TS_LoginPage;
import teststore_pagepkg.TS_ProductPage;
import teststore_pagepkg.TS_RegisterPage;

public class TS_ProductTest extends TS_BaseClass {
	
	@Test
	public void verifyProducts() throws InterruptedException {
		test=extent.createTest("Product");
		TS_RegisterPage rp= new TS_RegisterPage(driver);
		TS_LoginPage lp=new TS_LoginPage(driver);
		TS_ProductPage pro= new TS_ProductPage(driver);
		rp.clickRegLink();
		
		lp.setValues("Hari04", "hari@123");
		lp.clickLoginBtn();
		Thread.sleep(1000);
		
		pro.clickSkincare();
		Thread.sleep(1000);
		pro.clickFace();
		Thread.sleep(1000);
		pro.getProducts();
		pro.clickPdt();
		
	}
	

}
