package genericUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import elementRepository.Homepage;
import elementRepository.LoginPage;
public class BaseClassDivya {

	PropertyFileUtility property=new PropertyFileUtility();
	ExcelFileUtility excel=new ExcelFileUtility();
	WebDriverUtility web=new WebDriverUtility();
	 public WebDriver driver=null;
	
	
	@BeforeSuite
	public void Databasecon() {
		System.out.println("------Database Configurating----");
	}
	
	@BeforeClass
	public void beforeclassCongFig() throws IOException {
		String BROWSER = property.toReadDataFromPropertyFile("browser");
		String URL = property.toReadDataFromPropertyFile("url");
		if(BROWSER.equals("chrome")) {
			driver =new ChromeDriver();
		}else if(BROWSER.equals("fire")) {
			driver=new FirefoxDriver();
		}else if(BROWSER.equals("edge")) {
			driver =new EdgeDriver();
		}
	System.out.println("--Browser got Launched-----");
	web.toMaximize(driver);
	System.out.println("---Browser got maximized----");
	driver.get(URL);
	}
	
	@BeforeMethod
	public void beforemethodCongFig() throws IOException {
		String USERNAME = property.toReadDataFromPropertyFile("username");
		String PASSWORD = property.toReadDataFromPropertyFile("password");
		LoginPage lp=new LoginPage(driver);
		lp.getUsernameTextField().sendKeys(USERNAME);
		lp.getPasswordTextField().sendKeys(PASSWORD);
		lp.getLoginButton().click();
		System.out.println("--Logged in to Vtiger Application-----");
	}
	
	@AfterMethod
	public void afterMethodConFig() {
		Homepage hp=new Homepage(driver);
		web.toMouseHover(driver, hp.getLogoutEle());
		hp.getSignOutLink().click();
		System.out.println("---LOgged out from Vtiger application  ---");
	}
	
	@AfterClass
	public void afterclassConFig() {
		driver.quit();
		System.out.println("--To stop Server---");
	}
	
	@AfterSuite
	public void afterSuite() {
		System.out.println("------Database Disconnected----");
	}
	
	
	
	
	
	
	
	
	
}
