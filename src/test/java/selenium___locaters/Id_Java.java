package selenium___locaters;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Id_Java {
	
	public static void main(String[] args) throws InterruptedException {
		
		//launch the browser 
			
        // Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
		// Open a web page
		driver.get("https://www.facebook.com");
		
		//find user name text field
		driver.findElement(By.id("email")).sendKeys("surya");
		
		//find password text field
		driver.findElement(By.id("pass")).sendKeys("sur");
		
		//identify login button
		driver.findElement(By.name("login")).click();
		
		//explicit wait time in millisecond
		Thread.sleep(3000);		
				
		// OR, to completely shut down the browser and WebDriver session
		driver.quit();		
			
		
	}

}
