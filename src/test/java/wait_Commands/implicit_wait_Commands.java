package wait_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class implicit_wait_Commands {
	
    public static void main(String[] args) throws InterruptedException {
    	 	
            // Initialize the ChromeDriver (no System.setProperty needed)
            WebDriver driver = new ChromeDriver();
            
            // Maximize the window
            driver.manage().window().maximize();
            
            // Set implicit wait
            driver.manage().timeouts().implicitlyWait( Duration.ofSeconds(10));
            
            // Navigate to Flipkart
            driver.get("https://www.shoppersstack.com/");
            
            //explicit wait time in millisecond
    		Thread.sleep(30000);
                		
            // Identify the login button
            driver.findElement(By.id("loginBtn")).click();
            
            // Identify email text field
            driver.findElement(By.id("Email")).sendKeys("sun@11o");	
            
            // Identify password text field
            driver.findElement(By.id("Password")).sendKeys("1234567890");
            
            // Identify password text field
            driver.findElement(By.id("Login")).click();
            
    		//explicit wait time in millisecond
    		Thread.sleep(3000);
    				
    		// close the browser 
    		driver.quit();
        
    }
}