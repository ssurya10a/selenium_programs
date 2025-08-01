package actions_Class;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class mouce_Over {
	
	public static void main(String[] args) throws InterruptedException {
		
		//launch the browser 
		
        // Initialize the ChromeDriver
		WebDriver driver = new EdgeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
	    // Set implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
		// Open a web page
		driver.get("https://www.amazon.in/");
		
		// find an element 
		WebElement ele = driver.findElement(By.xpath("//span[@class='nav-line-2 ']"));

		//Creating object of an Actions class
		Actions action = new Actions(driver);

		//Performing the mouse hover action on the target element.
		action.moveToElement(ele).perform();
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
										
		// close the browser 
		driver.quit();
	}	

}
