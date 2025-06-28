package practise;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import elementRepository.ContactInfoPage;
import elementRepository.ContactPage;
import elementRepository.CreateContactPage;
import elementRepository.Homepage;
import elementRepository.LoginPage;
import genericUtility.ExcelFileUtility;
import genericUtility.PropertyFileUtility;
import genericUtility.WebDriverUtility;

public class DemoScriptWithGUAndPOM {

	public static void main(String[] args) throws IOException {

		PropertyFileUtility pfu = new PropertyFileUtility();
		ExcelFileUtility efu = new ExcelFileUtility();
		WebDriverUtility wdu = new WebDriverUtility();

		// To read the data from property file
		String URL = pfu.toReadDataFromPropertyFile("url");
		String BROWSER = pfu.toReadDataFromPropertyFile("browser");
		String USERNAME = pfu.toReadDataFromPropertyFile("username");
		String PASSWORD = pfu.toReadDataFromPropertyFile("password");

		// To read the data from excel file
		String LASTNAME = efu.toReadDataFromExcelFile("Contacts", 1, 2);

		// Step 1: Launch browser
		WebDriver driver = null;
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		wdu.toMaximize(driver);
		wdu.waitForElement(driver);

		// Step 2: Login to application with valid credentials
		driver.get(URL);
		LoginPage lp = new LoginPage(driver);
		lp.getUsernameTextField().sendKeys(USERNAME);
		;
		lp.getPasswordTextField().sendKeys(PASSWORD);
		;
		lp.getLoginButton().click();

		// Step 3: Navigate to contact link
		Homepage hp = new Homepage(driver);
		hp.getContactsLink().click();

		// Step 4: Click on create contact look up image
		ContactPage cp = new ContactPage(driver);
		cp.getContactIcon().click();

		// Step 5: Create contact with mandatory fields
		CreateContactPage ccp = new CreateContactPage(driver);
		ccp.getLastnameTextField().sendKeys(LASTNAME);

		// Step 6: Save and verify
		ccp.getSaveButton().click();
		ContactInfoPage cip = new ContactInfoPage(driver);
		String contInfo = cip.getContactInfo().getText();
		if (contInfo.contains(LASTNAME)) {
			System.out.println(contInfo + "------passed");
		} else {
			System.out.println(contInfo + "------failed");
		}

		// Step 7: Logout Application
		wdu.toMouseHover(driver, hp.getLogoutEle());
		hp.getSignOutLink().click();

		// Step 8: Close the browser
		driver.quit();

	}

}
