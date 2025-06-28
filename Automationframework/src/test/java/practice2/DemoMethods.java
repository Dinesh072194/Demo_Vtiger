package practice2;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.logging.FileHandler;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class DemoMethods {

	public  void tomaximize(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	public void tominimize(WebDriver driver) {
		driver.manage().window().minimize();
		
	}
	
	public void implicitylyWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	public void togetScreenShotofEntirePage(WebDriver driver) throws IOException {
		TakesScreenshot tsc=(TakesScreenshot) driver;
		File temp = tsc.getScreenshotAs(OutputType.FILE);
		File src = new File("./errorshorts/img.jpeg");
		org.openqa.selenium.io.FileHandler.copy(temp, src);
	}
	
}
