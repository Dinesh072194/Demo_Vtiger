package practise;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import genericUtility.ExcelFileUtility;
import genericUtility.PropertyFileUtility;
import genericUtility.WebDriverUtility;

public class DemoScriptWithDDTandWU {

	public static void main(String[] args) throws IOException {

		PropertyFileUtility pfuti = new PropertyFileUtility();
		ExcelFileUtility efutil = new ExcelFileUtility();
		WebDriverUtility wbutil = new WebDriverUtility();

		// To read data from property file
		String URL = pfuti.toReadDataFromPropertyFile("url");
		String BROWSER = pfuti.toReadDataFromPropertyFile("browser");
		String USERNAME = pfuti.toReadDataFromPropertyFile("username");
		String PASSWORD = pfuti.toReadDataFromPropertyFile("password");

		// To read data from excel file
		String LASTNAME = efutil.toReadDataFromExcelFile("Contacts", 1, 2);

		// Step 1: Launch browser
		WebDriver driver = null;
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		}

		wbutil.toMaximize(driver);
		wbutil.waitForElement(driver);

		// Step 2: Login to application with valid credentials
		driver.get(URL);
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();

		// Step 3: Navigate to contact link
		driver.findElement(By.linkText("Contacts")).click();

		// Step 4: Click on create contact look up image
		driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();

		// Step 5: Create contact with mandatory fields
		driver.findElement(By.name("lastname")).sendKeys(LASTNAME);

		// Step 6: Save and verify
		driver.findElement(By.xpath("//input[@value='  Save  ']")).click();
		String lastName = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if (lastName.contains("Dinesh joshua")) {
			System.out.println("Contact details saved successfully");
		}

		// Step 7: Logout Application
		WebElement logout = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		wbutil.toMouseHover(driver, logout);
		driver.findElement(By.linkText("Sign Out")).click();

		// Step 8: Close the browser
		driver.quit();

	}

}
