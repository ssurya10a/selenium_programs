package Web_element_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_web_element_methods_action {
	public static void main(String[] args) throws InterruptedException {
		
		//launch the browser 
			
        // Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
		// Open a web page
		driver.get("https://demowebshop.tricentis.com/");
		
		// identify search text field
		WebElement search = driver.findElement(By.name("q"));
		
		// enter text in search text field
		search.sendKeys("mobile");
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		// clear text in search text field
		search.clear();
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		// enter text in search text field
		search.sendKeys("computers");
		
		// submit on the search button
		driver.findElement(By.xpath("//input[@type='submit']")).submit();
		
		// click on login button
		driver.findElement(By.linkText("Log in")).click();
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		// close the browser 
		driver.quit();
		
		
	}	

}
