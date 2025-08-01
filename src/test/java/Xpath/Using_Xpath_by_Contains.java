package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_Xpath_by_Contains {
	public static void main(String[] args) throws InterruptedException {
		
		//launch the browser 
		
        // Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
		// Open a web page
		driver.get("https://demowebshop.tricentis.com/");

		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		//click on product by using xpath 
		driver.findElement(By.xpath("//a [contains(text(),'Build your own ch')]")).click();

		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		//click on add to cart by using xpath 
		driver.findElement(By.xpath("//input [contains(@id,'-72')]")).click();

		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		//click on shopping cart by using xpath 
		driver.findElement(By.xpath("//span [contains(text(),'Shop')]")).click();

		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		//click on check box by using xpath 
		driver.findElement(By.xpath("//input [contains(@name,'removef')]")).click();
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		//click on terms and condition check box by using xpath 
		driver.findElement(By.xpath("//input [contains(@name,'termso')]")).click();
	
		//click on terms and condition check box by using xpath 
		driver.findElement(By.xpath("//button [contains(@name, 'checkout')]")).click();
		
		//explicit wait time in millisecond
		Thread.sleep(3000);		
				
		// to completely shut down the browser and WebDriver session
	    //driver.quit();		
		 
	}

}
