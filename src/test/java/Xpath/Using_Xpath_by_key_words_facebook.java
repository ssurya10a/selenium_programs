package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_Xpath_by_key_words_facebook {
	
	public static void main(String[] args) throws InterruptedException {
		
		//launch the browser 
		
        // Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
		// Open a web page
		driver.get("https://www.facebook.com");

		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		//find email field using xpath group indexing 
		driver.findElement(By.xpath("//input[@type='text' and @name='email' ]")).sendKeys("surya");
		
		//find password field using xpath group indexing 
		driver.findElement(By.xpath("//input[@class='inputtext _55r1 _6luy _9npi' or @name='pass' ]")).sendKeys("sun");
		
		//identify login button using xpath group indexing 
		driver.findElement(By.name("//button")).click();
		
		
		//explicit wait time in millisecond
		Thread.sleep(3000);		
				
		// OR, to completely shut down the browser and WebDriver session
		driver.quit();		
		
	}

}
