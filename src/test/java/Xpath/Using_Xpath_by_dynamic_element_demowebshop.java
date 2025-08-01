package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_Xpath_by_dynamic_element_demowebshop {
	
	public static void main(String[] args) throws InterruptedException{
		
		//launch the browser 
		
        // Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
		// Open a web page
		driver.get("https://demowebshop.tricentis.com/");

		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		//find product price using xpath group dynamic element 
		WebElement price =  driver.findElement(By.xpath("//a[text()='Build your own expensive computer']/../../div[@class='add-info']/div/span"));
		
		System.out.println(price.getText());
		
		//explicit wait time in millisecond
		Thread.sleep(3000);		
				
		// OR, to completely shut down the browser and WebDriver session
		driver.quit();		
	}

}
