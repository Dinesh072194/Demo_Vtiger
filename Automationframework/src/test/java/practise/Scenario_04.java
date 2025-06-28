package practise;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Scenario_04 {

	public static void main(String[] args) {

		// Step 1: Launch the Browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		// Step 2: Login to application with valid credentials
		driver.get("http://localhost:8888/");
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("password");
		driver.findElement(By.id("submitButton")).click();

		// Step 3: Navigate to Organization link
		driver.findElement(By.linkText("Organizations")).click();

		// Step 4: Click on create organization look up image
		driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();

		// To Use Random
		Random r = new Random();
		int value = r.nextInt(1000);

		// Step 5: Create Organization with mandatory details
		driver.findElement(By.name("accountname")).sendKeys("Unique Technologies" + value);

		// Step 6: Select "Energy" in the industry dropdown
		WebElement dropDown = driver.findElement(By.name("industry"));
		Select dropd = new Select(dropDown);
		dropd.selectByValue("Energy");

		// Step 7: Select "Customer" in the Type dropdown
		WebElement type = driver.findElement(By.name("accounttype"));
		Select dropdo = new Select(type);
		dropdo.selectByValue("Customer");

		// Step 8: Save and Verify
		driver.findElement(By.xpath("//input[@value='  Save  ']")).click();
		String text = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if (text.contains("Unique Technologies"+value)) {
			System.out.println(text + "----------passed");
		} else {
			System.out.println(text + "----------failed");
		}

		// Step 9: Logout the application
		WebElement logout = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		Actions action = new Actions(driver);
		action.moveToElement(logout).perform();
		driver.findElement(By.linkText("Sign Out")).click();

		// Step 10: Close the browser
		driver.quit();

	}

}
