package pomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CreateNewcustomerPage extends BaseClass {

	public CreateNewcustomerPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	    @FindBy(xpath = "//input[@name='name']")
	    private WebElement customerNameTextField;
	    
	    @FindBy(xpath = "//input[@name='createCustomerSubmit']")
	    private WebElement  createCustomerButton;
	    
	   
		public WebElement getCustomerNameTextField() {
			return customerNameTextField;
		}

		public WebElement getCreateCustomerButton() {
			return createCustomerButton;
		}

		
		
		
}
