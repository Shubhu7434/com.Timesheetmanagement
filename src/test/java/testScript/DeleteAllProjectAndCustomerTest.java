package testScript;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genricLif.BaseTest;
import pomPages.HomePage;
import pomPages.LoginPage;
import pomPages.OpenTasksPage;
import pomPages.ProjectAndCustomerPage;

public class DeleteAllProjectAndCustomerTest extends BaseTest {
	
	@Test(groups = "IT")
	public void deleteAllProjectAndCustomer() throws EncryptedDocumentException, IOException
	{
		String username = lib.getDataFromExcelFile(EXCELPATH, SHEETNAME, 1, 0);
		String password = lib.getDataFromExcelFile(EXCELPATH, SHEETNAME, 1, 1);
		LoginPage lp = new LoginPage(driver);
		lp.loginIntoActitime(username, password);

		HomePage hp = new HomePage(driver);
		hp.clickOnTasksLink();
		
		OpenTasksPage otp = new OpenTasksPage(driver);
		otp.clickOnProjectAndCustomer();
		
		ProjectAndCustomerPage pacp = new ProjectAndCustomerPage(driver);
		pacp.clickOnAllDelete();
	}

}
