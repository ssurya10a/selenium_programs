package actions_Class;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class using_Drag_And_Drop {
	
public static void main(String[] args) throws InterruptedException {
		
		//launch the browser 
		
        // Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
	    // Set implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
		// Open a web page
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		
		// find an bunch of dragable and dropable element 
		WebElement draggable1 = driver.findElement(By.id("fourth"));
		WebElement draggable2 = driver.findElement(By.id("credit2"));
		WebElement draggable3 = driver.findElement(By.id("credit1"));
		WebElement draggable4 = driver.findElement(By.id("fourth"));
		
		WebElement droppable1 = driver.findElement(By.id("amt7"));		
		WebElement droppable2 = driver.findElement(By.id("bank"));	
		WebElement droppable3 = driver.findElement(By.id("loan"));
		WebElement droppable4 = driver.findElement(By.id("amt8"));
		
		//Creating object of an Actions class
		Actions action = new Actions(driver);

		//Performing the drag And Drop action on the target element.
		action.dragAndDrop(draggable1, droppable1).perform();
		
		//explicit wait time in millisecond
		Thread.sleep(3000);

		//Performing the drag And Drop action on the target element.
		action.dragAndDrop(draggable2, droppable2).perform();
		
		//explicit wait time in millisecond
		Thread.sleep(3000);

		//Performing the drag And Drop action on the target element.
		action.dragAndDrop(draggable3, droppable3).perform();
		
		//explicit wait time in millisecond
		Thread.sleep(3000);

		//Performing the drag And Drop action on the target element.
		action.dragAndDrop(draggable4, droppable4).perform();
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
	    // web element validation method
		WebElement perfect = driver.findElement(By.id("equal"));
		
		// to check element is displayed
		if(perfect.isDisplayed()) {
			System.out.println(perfect.getText());
		}
		else {
			System.out.println("perfect is not displayed");
		}
										
		// close the browser 
		driver.quit();
	}	

}
