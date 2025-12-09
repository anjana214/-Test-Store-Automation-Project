package teststore_testpkg;

import org.testng.annotations.Test;
import teststore_basepkg.TS_BaseClass;
import teststore_pagepkg.TS_RegisterPage;
import teststore_utilpkg.TS_Util;

public class TS_RegisterTest extends TS_BaseClass{

	@Test

	public void regVerify() {
		test=extent.createTest("Register Verification");
		TS_RegisterPage rp= new TS_RegisterPage  (driver);
		rp.clickRegLink();
		rp.clickContinue();
		rp.tickagree();
		String rxl="C:\\AUTOMATION\\SELENIUM\\TestStoreDataSheet.xlsx";
		String Sheet="Sheet1";
		int rowCount = TS_Util.getRowCount(rxl, Sheet);
		System.out.println(rowCount);

		for(int i = 1; i <= rowCount;i++ ) {
			int cellCount = TS_Util.getCellCount(rxl, Sheet, i); 
			System.out.println("Cell Count: "+cellCount);		

			for (int j = 0; j<cellCount; j += 10) {  

				String firstName = TS_Util.getCellValue(rxl, Sheet, i, j);
				System.out.println("First Name = " + firstName);
				String lastName = TS_Util.getCellValue(rxl, Sheet, i, j+1);
				System.out.println("Last Name = " + lastName);
				String email = TS_Util.getCellValue(rxl, Sheet, i, j+2);
				System.out.println("Email = " + email);
				String address = TS_Util.getCellValue(rxl, Sheet, i, j+3);
				System.out.println("Address = " + address);
				String city = TS_Util.getCellValue(rxl, Sheet, i, j+4);
				System.out.println("City = " + city);
				String postcode = TS_Util.getCellValue(rxl, Sheet, i, j+5);
				System.out.println("Postcode = " + postcode);
				String loginName = TS_Util.getCellValue(rxl, Sheet, i, j+6);
				System.out.println("Login Name = " + loginName);
				String password = TS_Util.getCellValue(rxl, Sheet, i, j+7);
				System.out.println("Password = " + password);
				String confirmpassword = TS_Util.getCellValue(rxl, Sheet, i, j+8);
				System.out.println("Confirm Password = " + confirmpassword);

				rp.fillform( firstName, lastName, email, address, city, postcode, loginName, password, confirmpassword );
				rp.verifyDropdown();
				rp.continueClick();
			}
		}
	}
}

