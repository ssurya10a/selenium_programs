package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_Xpath_by_key_words {
	
	public static void main(String[] args) throws InterruptedException{
		
		//launch the browser 
		
        // Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
		// Open a web page
		driver.get("https://www.flipkart.com/");
		
		//find search text field 
		driver.findElement(By.name("q")).sendKeys("victus"+Keys.ENTER);
		
		//select a Laptops under categories using or keyword
		driver.findElement(By.xpath("//a[@class='hEjLuS WyLc0s' or contains(@href, '/laptops/pr?sid=6bo,b5g&q=victus&otrack')]")).click();
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		//select a product using and keyword 
		WebElement price =  driver.findElement(By.xpath("//a[@class='CGtC98' and contains(@href, '/hp-victus-intel-core-i5-12th-gen-12450h-8-gb-512-gb-ssd-windows-11-p')]//div[@class='Nx9bqj _4b5DiR']"));

		// printing the selected product price 
		System.out.println(price.getText());


		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		// OR, to completely shut down the browser and WebDriver session
		driver.quit();
	}

}