package pomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CreateUserPage extends BaseClass {

	public CreateUserPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath = "//input[@value='Create New User']")
	private WebElement createUserButton;

	public WebElement getCreateUserButton() {
		return createUserButton;
	}
	
	//click on create new user button 
	public void clickOnCreateNewUser()
	{
		createUserButton.click();
	}
}
