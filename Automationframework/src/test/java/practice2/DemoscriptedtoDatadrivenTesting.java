package practice2;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DemoscriptedtoDatadrivenTesting {

	public static void main(String[] args) throws IOException {
		FrompropertyFile fpf = new FrompropertyFile();
		FromExcelFile fef = new FromExcelFile();

		// To read Data from Property File
		String BROWSER = fpf.toreadDtafrompropertyfile("browser");
		String URL = fpf.toreadDtafrompropertyfile("url");
		String USERNAME = fpf.toreadDtafrompropertyfile("username");
		String PASSWORD = fpf.toreadDtafrompropertyfile("password");

		// TO read Data from Excel File
		fef.toreadDatafromExcelFile("Contacts", 1, 2);

		// To Launch Browser
		WebDriver driver = null;
		if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
			if (BROWSER.equals("chrome")) {
				driver = new ChromeDriver();
				if (BROWSER.equals("firefox")) {
					driver = new FirefoxDriver();
				}
			}
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Login with vaild Credentials
		driver.get(URL);
		driver.findElement(By.name(USERNAME)).sendKeys("username");
		driver.findElement(By.name(PASSWORD)).sendKeys("password");
		driver.findElement(By.id("submitButton")).click();

	}

}
