package tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.ExcelUtils;

// first we will extends the Base test class for all test class


public class LoginTest extends BaseTest{
	
	public Object [][] getLoginDasta() throws IOException{
		
		String filePath=System.getenv("user.dir")+"/test-data/TestData.xlsx";
		ExcelUtils.loadExcel(filePath, "Login");
		int rowcount= ExcelUtils.getRowCount();
		
		Object [][] data=new Object[rowcount-1][2];
		
		for (int i=1; i<rowcount; i++) {
			data [i-1][0]=ExcelUtils.getCellData(i, 0); //username
			data [i-1][1]=ExcelUtils.getCellData(i, 1); //password
		}
		
		ExcelUtils.closeExcell();
		return data;
	}
	
	// using method we can use test data 
	
	@DataProvider(name="Logindata")
	
	public Object [][] getData(){
		return new Object [][] {
			{"admin@yourstore.com","admin"},
			{"admin@yourstore.com","admin1"},
		};
	}
	
	
	
	@Test(dataProvider="Logindata")
	public void validatedlogin(String userName, String password) {
	
		LoginPage loginpg =new LoginPage(driver);  // creating an loging page object 
	

	              loginpg.varifyedthelogin (userName);
	              loginpg.userpassword( password);
	              loginpg.clickLogin();
	              System.out.println("Print the PageTitle"   + driver.getTitle());
	              Assert.assertEquals(driver.getTitle(), "Just a moment...");
	
	}

}
