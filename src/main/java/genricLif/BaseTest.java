package genricLif;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

//import com.beust.jcommander.Parameter;


public class BaseTest   implements  IAutoConstant  {
	
	public WebDriver driver;
	
    public static WebDriver sdriver ;
    public Flib lib;
	@Parameters("browser")
	@BeforeClass(alwaysRun = true)
	public void launchBrowser(@Optional("Chrome") String browser) throws IOException
	{
		 lib = new Flib();
	   // String browser = lib.getDataFromPropertyFile(PROPPATH, BROWSERKEY);
	    String  url = lib.getDataFromPropertyFile(PROPPATH, URLKEY);
	    Reporter.log("==Lauching"+browser+"Browser==",true);
	    
	    if(browser.equals("Chrome"))
	    {
	    	driver = new ChromeDriver();
	    	driver.manage().window().maximize();
	    }
	    else if(browser.equals("Firebox"))
	    {
	    	driver= new FirefoxDriver();
	    	driver.manage().window().maximize();
	    }
	    else if (browser.equals("edge"))
	    {
	    	driver= new EdgeDriver();
	    	driver.manage().window().maximize();
	    }
	    else
	    {
	    	Reporter.log("Invalid Browser");
	    }
	    sdriver = driver;
	    
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds( TIMESECONDS));
	    driver.get(url);
	    
	}
	
	@AfterClass
	public void closeBrowser()
	{
		driver.quit();
	}
	    
		
}
