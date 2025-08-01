package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_Xpath_by_functions {
	
	public static void main(String[] args) throws InterruptedException{
		
		//launch the browser 
		
        // Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
		// Open a web page
		driver.get("https://www.flipkart.com/");
		
		//find search text field 
		driver.findElement(By.name("q")).sendKeys("toys");
		
		//using name
		driver.findElement(By.xpath("//*[name()= 'svg'][@width='24']")).click();
		
		//using starts-with()
		driver.findElement(By.xpath("//a[starts-with(text(),'Action')]")).click();
		
		//using normalized-space()
		//driver.findElement(By.xpath("input[normalized-space(@aria-label='Emailaddressorphonenumber')]"));
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		// OR, to completely shut down the browser and WebDriver session
		driver.quit();
	}

}