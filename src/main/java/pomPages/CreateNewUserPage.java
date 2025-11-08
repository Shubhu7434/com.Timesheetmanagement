package pomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CreateNewUserPage extends BaseClass {

	public CreateNewUserPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(name = "username")
	private WebElement unTextField;
	
	@FindBy(xpath = "//input[@name='passwordText']")
	private WebElement pwdTextField;
	
	@FindBy(xpath  = "//input[@name='passwordTextRetype']")
	private WebElement retyapePwdTextField;
	
	@FindBy(xpath = "//input[@name='firstName']")
	private WebElement firstNameTextFeild;
	
	@FindBy(xpath = "//input[@name='lastName']")
	private WebElement lastNameTextFeild;
	
	@FindBy(xpath = "//input[@name='overtimeTracking']")
	private WebElement overTimeCheckBox;
	
	@FindBy(xpath = "//input[contains(@value,'Create User')]")
	private WebElement createUserButton;
	
	@FindBy(xpath = "//input[contains(@value,' Cancel ')]")
	private WebElement cancleButton;

	public WebElement getUnTextField() {
		return unTextField;
	}

	public WebElement getPwdTextField() {
		return pwdTextField;
	}

	public WebElement getRetyapePwdTextField() {
		return retyapePwdTextField;
	}

	public WebElement getFirstNameTextFeild() {
		return firstNameTextFeild;
	}

	public WebElement getLastNameTextFeild() {
		return lastNameTextFeild;
	}

	public WebElement getOverTimeCheckBox() {
		return overTimeCheckBox;
	}

	public WebElement getCreateUserButton() {
		return createUserButton;
	}

	public WebElement getCancleButton() {
		return cancleButton;
	}
	
	//create user method 
	public void createUser(String username, String password , String firstName , String lastName )
	{
		unTextField.sendKeys(username);
		pwdTextField.sendKeys(password);
		retyapePwdTextField.sendKeys(password);
		firstNameTextFeild.sendKeys(firstName);
		lastNameTextFeild.sendKeys(lastName);
		overTimeCheckBox.click();
		createUserButton.click();
	}
	
	
	

}
