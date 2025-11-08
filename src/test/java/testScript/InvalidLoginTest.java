package testScript;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genricLif.BaseTest;
import genricLif.Flib;
import pomPages.LoginPage;

public class InvalidLoginTest extends BaseTest {
	
	@Test(groups = "IT")
	public void invalidLogin() throws EncryptedDocumentException, IOException
	{
		Flib lib = new Flib();
		int rc = lib.getRowCount(EXCELPATH, INVALIDSHEET);
		System.out.println(rc);
		for (int i = 1; i <= rc; i++) {
			String username = lib.getDataFromExcelFile(EXCELPATH, INVALIDSHEET, i, 0);
			String password = lib.getDataFromExcelFile(EXCELPATH, INVALIDSHEET, i, 1);
			LoginPage lp = new LoginPage(driver);
			lp.invalidLoginIntoActitime(username, password);


	}
	   
	}

}
