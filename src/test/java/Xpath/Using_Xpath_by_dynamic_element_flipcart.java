package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_Xpath_by_dynamic_element_flipcart {
	
	public static void main(String[] args) throws InterruptedException{
		
		//launch the browser 
		
        // Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
		// Open a web page
		driver.get("https://www.flipkart.com/");
		
		//find search text field 
		driver.findElement(By.xpath("//input")).sendKeys("victus"+Keys.ENTER);
		
		//find product price using xpath group dynamic element 
		WebElement price =  driver.findElement(By.xpath("(//div [contains(text(),'HP Victus Intel Core i7 13th Gen 136+- 20H')]/../../div[@class='col col-5-12 BfVC2z']/div/div/div)[1]"));

		System.out.println(price.getText());
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		// OR, to completely shut down the browser and WebDriver session
		driver.quit();
	}

}
