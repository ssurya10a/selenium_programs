package actions_Class;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mouce_Actions {
	
	public static void main(String[] args) throws InterruptedException {
		
		//launch the browser 
		
        // Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
	    // Set implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
		// Open a web page
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		
		// find an element 
		WebElement rightclick = driver.findElement(By.xpath("//span[@class=\"context-menu-one btn btn-neutral\"]"));
		
		// find an element
		WebElement doubleclick = driver.findElement(By.xpath("//button[@ondblclick='myFunction()']"));
		
		// right click on element 
		Actions  act = new Actions(driver);
		 
		act.contextClick(rightclick).perform();
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		// left click on a element
		act.click(rightclick).perform();		
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		
		// double click on a element 
		act.doubleClick(doubleclick).perform();
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
								
		// close the browser 
		driver.quit();
	}

}
