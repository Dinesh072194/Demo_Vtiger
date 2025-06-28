package practise;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scenario_05 {

	public static void main(String[] args) {

		// Step 1:Launch Browser
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		// Step 2: Login to application with valid credentials
		driver.get("http://localhost:8888/");
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("password");
		driver.findElement(By.id("submitButton")).click();

		// Step 3: Navigate to contact link
		driver.findElement(By.linkText("Contacts")).click();

		// Step 4: Click on create contact look up image
		driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();

		// Step 5: Create contact with mandatory fields
		driver.findElement(By.name("lastname")).sendKeys("Baskerviji");

		// Step 6: Select the Organization from Organization lookup image
		driver.findElement(By.xpath("//input[@name='account_name']/..//img[@title='Select']")).click();

		String parentId = driver.getWindowHandle();
		Set<String> allIds = driver.getWindowHandles();
		allIds.remove(parentId);
		for (String id : allIds) {
			WebDriver title = driver.switchTo().window(id);
			String printTitle = title.getTitle();
			System.out.println(printTitle);
			}
		

		driver.findElement(By.linkText("Sheba traders")).click();
		driver.switchTo().window(parentId);

		// Step 7: Save and Verify
		driver.findElement(By.xpath("//input[@value='  Save  ']")).click();
		String text = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if (text.contains("Baskerviji")) {
			System.out.println(text + "----------passed");
		} else {
			System.out.println(text + "----------failed");
		}

		// Step 8: Logout the application
		WebElement logout = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		Actions action = new Actions(driver);
		action.moveToElement(logout).perform();
		driver.findElement(By.linkText("Sign Out")).click();

		// Step 9: Close the browser
		driver.quit();

	}

}
