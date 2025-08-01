package Relative___locaters;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Using_Relative_locaters_below_above {
public static void main(String[] args) throws InterruptedException {
		
		//launch the browser 
			
        // Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
		// Open a web page
		driver.get("https://www.facebook.com/");
		
		// identify password text field
		WebElement pswd = driver.findElement(By.id("pass"));
		
		// identify user name text field
		WebElement un = driver.findElement(RelativeLocator.with(By.tagName("input")).above(pswd));
		
		un.sendKeys("surya");
		pswd.sendKeys("guessmypassword");
		
		//identify login button
		driver.findElement(RelativeLocator.with(By.tagName("button")).below(pswd)).click();
		
		//explicit wait time in millisecond
		Thread.sleep(10000);
		
		// to completely shut down the browser and WebDriver session
		driver.quit();
		
	}	
}
