package using_Java_Script_exicuter;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Handel_the_scroll_bar {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		//launch the browser 
				
        // Initialize the ChromeDriver
		WebDriver driver = new EdgeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
	    // Set implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
		// Navigate to a web page
		driver.get("https://www.amazon.in/");

		//explicit wait time in millisecond
		Thread.sleep(3000);		
		
		// scroll the web page using hard coded coordinates
		JavascriptExecutor js = (JavascriptExecutor) driver; 
		js.executeScript("window.scrollBy(100, 700)");

		//explicit wait time in millisecond
		Thread.sleep(3000);		
		
		//scroll till bottom of the web page 
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		//scroll till top of the web page 
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
				
		// Identify the element
		WebElement sell = driver.findElement(By.xpath("//a[text()='Sell on Amazon']"));
		int x = sell.getLocation().getX();
		int y = sell.getLocation().getY();
		
		//scroll action using element coordinate
		js.executeScript("window.scrollBy("+x+","+y+")");
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		// scroll the web page using element reference
		//js.executeScript("argument[0], scrollIntoView(true)", sell);
		
		//explicit wait time in millisecond
		Thread.sleep(3000);		
		
		// close the browser 
		driver.quit();
		
	}
}
