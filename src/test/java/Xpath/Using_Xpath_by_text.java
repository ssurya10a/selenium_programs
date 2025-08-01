package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_Xpath_by_text {
	public static void main(String[] args) throws InterruptedException {
		
		//launch the browser 
		
        // Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
		// Open a web page
		driver.get("https://demowebshop.tricentis.com/");
		
		//click on Register by using xpath 
		driver.findElement(By.xpath("//a [text()='Register']")).click();
		
		//click on Male by using xpath 
		driver.findElement(By.xpath("//label [text()='Male']")).click();

		//enter value by using xpath 
		driver.findElement(By.xpath("//input [@name=\'FirstName\']")).sendKeys("surya");

		//enter value by using xpath 
		driver.findElement(By.xpath("//input [@name='LastName']")).sendKeys("s");

		//enter value by using xpath 
		driver.findElement(By.xpath("//input [@name='Email']")).sendKeys("surya10b@damm.com");

		//enter value by using xpath 
		driver.findElement(By.xpath("//input [@name='Password']")).sendKeys("surya10b@damm");
		
		//enter value by using xpath 
		driver.findElement(By.xpath("//input [@name='ConfirmPassword']")).sendKeys("surya10b@damm");
		
		//click on Register by using xpath 
		driver.findElement(By.xpath("//input [@name='register-button']")).click();
		
		//explicit wait time in millisecond
		Thread.sleep(3000);		
				
		// to completely shut down the browser and WebDriver session
		driver.quit();		
	}

}
