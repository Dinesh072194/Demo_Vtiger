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
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import elementRepository.Homepage;
import elementRepository.LoginPage;
  
public class BaseClass {
	
	PropertyFileUtility pfu = new PropertyFileUtility();
	ExcelFileUtility efu = new ExcelFileUtility();
	WebDriverUtility wdu = new WebDriverUtility();
	public WebDriver driver = null;
	public static WebDriver sDriver;  //Listeners
	
	@BeforeSuite(groups={"Smoke","Regression"})
	public void beforeSuiteConfig() {
		System.out.println("--Database Connection Established");
	}
	
	//@Parameters("browser")
	//@BeforeTest
	@BeforeClass(groups={"Smoke","Regression"})
	public void beforeClassConfig(/*String BROWSER*/) throws IOException {
		String BROWSER = pfu.toReadDataFromPropertyFile("browser");
		String URL = pfu.toReadDataFromPropertyFile("url");
				if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		sDriver = driver;//Listeners 
		System.out.println("Browser got launched");
		wdu.toMaximize(driver);
		System.out.println("Browser got maximized");
		wdu.waitForElement(driver);
		driver.get(URL);
	}
	
	@BeforeMethod(groups={"Smoke","Regression"})
	public void beforeMethodConfig() throws IOException {
		String USERNAME = pfu.toReadDataFromPropertyFile("username");
		String PASSWORD = pfu.toReadDataFromPropertyFile("password");
		LoginPage lp = new LoginPage(driver);
		lp.getUsernameTextField().sendKeys(USERNAME);
		lp.getPasswordTextField().sendKeys(PASSWORD);
		lp.getLoginButton().click();
		System.out.println("Logged in to vtiger");
	}
	
	@AfterMethod(groups={"Smoke","Regression"})
	public void afterMethodConfig() {
		Homepage hp = new Homepage(driver);
		wdu.toMouseHover(driver, hp.getLogoutEle());
		hp.getSignOutLink().click();
		System.out.println("Logged out form Vtiger");
	}
	
	@AfterClass(groups={"Smoke","Regression"})
	public void afterClassConfig() {
		driver.quit();
		System.out.println("Browser got closed");
	}
	
	@AfterSuite(groups={"Smoke","Regression"})
	public void afterSuiteConfig() {
		System.out.println("---Database connection Disconnected---");
	}	

}
