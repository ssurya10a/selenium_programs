package wait_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;

public class Fluent_wait_is_cilckable_wait_Commands {
	
	public static void main(String[] args) throws InterruptedException {
		
		// Initialize the ChromeDriver (no System.setProperty needed)
        WebDriver driver = new ChromeDriver();
        
        // Maximize the window
        driver.manage().window().maximize();
        
        // Set implicit wait
        driver.manage().timeouts().implicitlyWait( Duration.ofSeconds(10));
        
        // Navigate to Flipkart
        driver.get("https://www.facebook.com/");
		
        // syntax for fluent wait
        FluentWait<WebDriver> wait  = new FluentWait<WebDriver>(driver);
        
        wait.withTimeout(Duration.ofSeconds(10));
        wait.pollingEvery(Duration.ofSeconds(1));
        wait.ignoring(Exception.class);
        
        // Identify Forgotten password? link
        driver.findElement(By.linkText("Forgotten password?")).click();
        
        //explicit wait time in millisecond
		Thread.sleep(3000);
				
		// close the browser 
		driver.quit();
	}

}
