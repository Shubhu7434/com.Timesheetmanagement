package pomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import genricLif.BaseTest;

public class CreateNewProjectPage extends BaseClass {

	public CreateNewProjectPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//select[@name='customerId']")
	private WebElement customerDropdown;

	@FindBy(xpath = "//input[@name='name']")
	private WebElement projectNameTextField;

	@FindBy(xpath = "//input[@name='createProjectSubmit']")
	private WebElement createProjectButton;

	public WebElement getCustomerDropdown() {
		return customerDropdown;
	}

	public WebElement getProjectNameTextField() {
		return projectNameTextField;
	}

	public WebElement getCreateProjectButton() {
		return createProjectButton;
	}

	// create method for customer and project
	
	public void createCustomerAndProject(String customerName , String projectName)
	{
	
		CreateNewcustomerPage page = new CreateNewcustomerPage(BaseTest.sdriver);
		page.getCustomerNameTextField().sendKeys(customerName);
		page.getCreateCustomerButton().click();
		ProjectAndCustomerPage pp = new ProjectAndCustomerPage(BaseTest.sdriver);
		pp.ClickCreateNewProjectButton();
		Select s = new Select(customerDropdown);
		s.selectByVisibleText(customerName);
		projectNameTextField.sendKeys(projectName);
		createProjectButton.click();
		
		
	}

}
