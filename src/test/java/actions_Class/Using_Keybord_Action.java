package actions_Class;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class Using_Keybord_Action {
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
		
		// find a element
		WebElement search = driver.findElement(By.id("twotabsearchtextbox"));
		
		//Creating object of an Actions class
		Actions action = new Actions(driver);
				
		action.moveToElement(search).click().keyDown(Keys.SHIFT).sendKeys("victus").keyUp(Keys.SHIFT).sendKeys(Keys.ENTER).build().perform();
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
				
		// close the browser 
		driver.quit();
	}	


}
