package testScript;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genricLif.BaseTest;
import genricLif.Flib;
import pomPages.LoginPage;

public class ValidLoginTest extends BaseTest {
	
	@Test(groups = "FT")
	
	public void login() throws EncryptedDocumentException, IOException {
		  Flib lib = new Flib();
		 String username = lib.getDataFromExcelFile(EXCELPATH, SHEETNAME, 1, 0);
	      String password = lib.getDataFromExcelFile(EXCELPATH, SHEETNAME,1 , 1);
		LoginPage lp = new LoginPage(driver);
		lp.loginIntoActitime(username, password);
	

	}

}
