package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_Xpath_by_Attribute {
	public static void main(String[] args) throws InterruptedException {
		
		//launch the browser 
		
        // Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
		// Open a web page
		driver.get("https://demowebshop.tricentis.com/");
		
		//find search field using xpath 
		driver.findElement(By.xpath("//input [@value='Search store']")).sendKeys("mobile");
		
		//find search button using xpath 
		driver.findElement(By.xpath("//input [@value='Search']")).click();
		
		//explicit wait time in millisecond
		Thread.sleep(3000);		
				
		// to completely shut down the browser and WebDriver session
		driver.quit();		
			
	}	
	
		
}
