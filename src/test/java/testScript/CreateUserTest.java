package testScript;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genricLif.BaseTest;
import genricLif.Flib;
import genricLif.WorkLib;
import pomPages.CreateNewUserPage;
import pomPages.CreateUserPage;
import pomPages.HomePage;
import pomPages.LoginPage;

public class CreateUserTest extends BaseTest {

	@Test(groups = "ST")

	public void crateUser() throws EncryptedDocumentException, IOException, InterruptedException {

		String username = lib.getDataFromExcelFile(EXCELPATH, SHEETNAME, 1, 0);
		String password = lib.getDataFromExcelFile(EXCELPATH, SHEETNAME, 1, 1);
		LoginPage lp = new LoginPage(driver);
		lp.loginIntoActitime(username, password);

		HomePage hp = new HomePage(driver);
		hp.clickOnUserLink();
		CreateUserPage cup = new CreateUserPage(driver);
		cup.clickOnCreateNewUser();
		CreateNewUserPage cnp = new CreateNewUserPage(driver);
		Flib lib = new Flib();
		WorkLib wlib = new WorkLib();
		String username1 = lib.getDataFromExcelFile(EXCELPATH, USERSHEETNAME, 1, 0);
		String password1 = lib.getDataFromExcelFile(EXCELPATH, USERSHEETNAME, 1, 1);
		String fiestname = lib.getDataFromExcelFile(EXCELPATH, USERSHEETNAME, 1, 2);
		String lastname = lib.getDataFromExcelFile(EXCELPATH, USERSHEETNAME, 1, 3);
		cnp.createUser(username1 + wlib.randomNo(), password1 + wlib.randomNo(), fiestname + wlib.randomNo(),
				lastname + wlib.randomNo());

	}

}
