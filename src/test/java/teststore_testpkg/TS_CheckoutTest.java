

package teststore_testpkg;

import org.testng.annotations.Test;

import teststore_basepkg.TS_BaseClass;
import teststore_pagepkg.TS_CheckoutPage;
import teststore_pagepkg.TS_LoginPage;
import teststore_pagepkg.TS_ProductPage;
import teststore_pagepkg.TS_RegisterPage;

public class TS_CheckoutTest extends TS_BaseClass{
	@Test
	public void verifyCheckout() throws InterruptedException {
		test=extent.createTest("Checkout Verification");
		TS_RegisterPage rp= new TS_RegisterPage(driver);
		TS_LoginPage lp=new TS_LoginPage(driver);
		TS_ProductPage pro= new TS_ProductPage(driver);
		TS_CheckoutPage chk=new TS_CheckoutPage(driver);

		rp.clickRegLink();
		Thread.sleep(1000);
		lp.setValues("Hari04", "hari@123");
		Thread.sleep(1000);
		lp.clickLoginBtn();
		Thread.sleep(1000);
		pro.clickSkincare();
		Thread.sleep(1000);
		pro.clickFace();
		Thread.sleep(1000);
		pro.clickPdt();
		Thread.sleep(1000);
		chk.clickCart();
		Thread.sleep(1000);
		chk.clickCheckout();
		Thread.sleep(1000);
		chk.clickConfirmOrder();
		String msg = chk.getOrderSuccessMessage();
		System.out.println("Order Success: " + msg);
	}
}


