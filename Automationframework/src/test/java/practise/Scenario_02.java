package practise;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scenario_02 {

	public static void main(String[] args) {

		// Step 1: Launch browser
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		// Step 2: Login to application with valid credentials
		driver.get("http://localhost:8888/");
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("password");
		driver.findElement(By.id("submitButton")).click();

		// Step 3: Navigate to Organization Link
		driver.findElement(By.linkText("Organizations")).click();

		// Step 4: Click on create organization look up image
		driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();

		// To Use Random
		Random r = new Random();
		int value = r.nextInt(1000);

		// Step 5: Create Organization with mandatory details
		driver.findElement(By.name("accountname")).sendKeys("Jspiders"+value);

		// Step 6: Save and verify
		driver.findElement(By.xpath("//input[@value='  Save  ']")).click();
		String orgName = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if (orgName.contains("Jspiders"+value)) {
			System.out.println(orgName + "------passed");
		} else {
			System.out.println(orgName + "------Failed");
		}

		// Step 7: Logout the application
		WebElement logout = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		Actions action = new Actions(driver);
		action.moveToElement(logout).perform();
		driver.findElement(By.linkText("Sign Out")).click();

		// Step 8: Close the browser
		driver.quit();

	}

}
