package actions_Class;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class scroll_and_scroll_to_element {
	
	public static void main(String[] args) throws InterruptedException {
		
		//launch the browser 
		
        // Initialize the ChromeDriver
		WebDriver driver = new EdgeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
	    // Set implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
		// Navigate to a web page
		driver.get("https://www.amazon.in/");
		
		//Creating object of an Actions class
		Actions action = new Actions(driver);
		
		//explicit wait time in millisecond
		Thread.sleep(3000);

		//Performing the mouse hover action on the target element.
		action.scrollByAmount(0, 700).perform();
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		// find a element
		WebElement ele = driver.findElement(By.xpath("//div[@class='nav-logo-base nav-sprite']"));
		
		// scroll till element is visible
		action.scrollToElement(ele).perform();
			
		//explicit wait time in millisecond
		Thread.sleep(3000);
				
		// close the browser 
		driver.quit();
	}	

}
