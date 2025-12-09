package teststore_testpkg;

import org.testng.annotations.Test;

import teststore_basepkg.TS_BaseClass;
import teststore_pagepkg.TS_LoginPage;
import teststore_pagepkg.TS_RegisterPage;
import teststore_utilpkg.TS_Util;

public class TS_LoginTest extends TS_BaseClass {

	@Test
	public void loginVerify() {
		test=extent.createTest("Login Verification");
		TS_RegisterPage rp= new TS_RegisterPage(driver);
		TS_LoginPage lp= new TS_LoginPage(driver);
		rp.clickRegLink();
		String lxl="C:\\AUTOMATION\\SELENIUM\\TestStoreDataSheet.xlsx";
		String Sheet= "Sheet2";
		int rowCount= TS_Util.getRowCount(lxl, Sheet);
		System.out.println(rowCount);

		for(int i = 1;i<=rowCount;i++) {
			int cellCount=TS_Util.getCellCount(lxl, Sheet, i);
			System.out.println(cellCount);

			for(int j=0;j<cellCount;j+=2) {
				String Loginname= TS_Util.getCellValue(lxl, Sheet, i, j);
				System.out.println(Loginname);
				String Password=TS_Util.getCellValue(lxl, Sheet, i, j+1);
				System.out.println(Password);

				lp.setValues(Loginname,Password);
				lp.clickLoginBtn();
			}
		}


	}
}