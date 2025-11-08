package pomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BaseClass {

	public HomePage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//a[@class='content users']")
	private WebElement userlink;

	@FindBy(xpath = "//a[@class='content tasks']")
	private WebElement taskslink;

	@FindBy(xpath = "//a[text()='Logout']")
	private WebElement logoutlink;

	public WebElement getUserlink() {
		return userlink;
	}

	public WebElement getTaskslink() {
		return taskslink;
	}

	public WebElement getLogoutlink() {
		return logoutlink;
	}

	// click on user link
	public void clickOnUserLink() {
		userlink.click();
	}

	// click on tasks link
	public void clickOnTasksLink()
	{
		taskslink.click();
	}
	
	//click on logout link
	public void clickOnLogoutLink()
	{
		logoutlink.click();
	}

}
