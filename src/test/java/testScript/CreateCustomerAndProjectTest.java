package testScript;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;


import genricLif.BaseTest;
import genricLif.Flib;
import genricLif.WorkLib;
import pomPages.CreateNewProjectPage;
import pomPages.HomePage;
import pomPages.LoginPage;
import pomPages.OpenTasksPage;
import pomPages.ProjectAndCustomerPage;

public class CreateCustomerAndProjectTest extends BaseTest {
	
	@Test(groups = {"RT" , "ST"})
	public void createCustomerAndProject() throws EncryptedDocumentException, IOException
	{
		//login
		 String username = lib.getDataFromExcelFile(EXCELPATH, SHEETNAME, 1, 0);
	      String password = lib.getDataFromExcelFile(EXCELPATH, SHEETNAME,1 , 1);
	      
	      LoginPage lp = new LoginPage(driver);
	      lp.loginIntoActitime(username, password);
		
		//click on task 
		HomePage hp = new HomePage(driver);
		hp.clickOnTasksLink();
		
		//click on project and customer
		OpenTasksPage otp = new OpenTasksPage(driver);
		otp.clickOnProjectAndCustomer();
		
		//click on create new customer button
		ProjectAndCustomerPage pacp = new ProjectAndCustomerPage(driver);
		pacp.clickCreateNewCustomerButton();
		
		//fetching the data 
		Flib lib = new Flib();
		WorkLib wlib = new WorkLib();
	String customerName = lib.getDataFromExcelFile(EXCELPATH, CUSTOMERSHEET, 1, 0)+wlib.randomNo();
	String projectName = lib.getDataFromExcelFile(EXCELPATH, CUSTOMERSHEET, 1, 1)+wlib.randomNo();
	
	//create customer and project
	CreateNewProjectPage cnpp = new CreateNewProjectPage(driver);
	cnpp.createCustomerAndProject(customerName ,projectName);
	
		
	}

}
