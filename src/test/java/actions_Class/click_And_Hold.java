package actions_Class;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class click_And_Hold {
	
	public static void main(String[] args) throws InterruptedException {
		
		//launch the browser 
		
        // Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
	    // Set implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
		// Open a web page
		driver.get("https://demoapps.qspiders.com/ui/clickHold?sublist=0");
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
				
		// find an element 
		WebElement ele = driver.findElement(By.id("circle"));

		//Creating object of an Actions class
		Actions action = new Actions(driver);

		//Performing click and hold action on the target element.
		action.clickAndHold(ele).perform();
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		//Performing click and hold action on the target element.
		action.release(ele).perform();
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
				
		// close the browser 
		driver.quit();
	}	

}
