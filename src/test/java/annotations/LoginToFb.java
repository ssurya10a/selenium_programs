package annotations;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import annotationsBase.BaseClass;

public class LoginToFb extends BaseClass {
	@Test
	public void lofintTest() throws InterruptedException {
		// launch the browser

		// Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();

		// Maximize the browser window
		driver.manage().window().maximize();

		// Set implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Open a web page
		driver.get("https://www.facebook.com/");

		// Login
		driver.findElement(By.id("email")).sendKeys("surya");
		driver.findElement(By.id("pass")).sendKeys("sena");
		driver.findElement(By.id("login")).click();
		
		// Dead wait
		Thread.sleep(3000);
		
		// Close the browser
		driver.quit();

	}

}
