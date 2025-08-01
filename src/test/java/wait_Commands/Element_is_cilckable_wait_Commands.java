package wait_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Element_is_cilckable_wait_Commands {
	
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
		Thread.sleep(15000);
            		
        // Identify the login button
        WebElement login = driver.findElement(By.id("loginBtn"));
        
        // Explicit wait 
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // wait till element is visible
       	wait.until(ExpectedConditions.visibilityOf(login));
        
       	// click on login button
        login.click();
        
        // Explicit wait using title contains
        String title = "ShoppersStack | Login";       
    	wait.until(ExpectedConditions.titleContains(title));
    	
    	// Identify email text field
        driver.findElement(By.id("Email")).sendKeys("sun@11o");	
        
        // Identify password text field
        driver.findElement(By.id("Password")).sendKeys("1234567890");
        
        // wait until login is click able
        WebElement Login = driver.findElement(By.id("Login"));
        wait.until(ExpectedConditions.elementToBeClickable(Login));
        
        //explicit wait time in millisecond
		Thread.sleep(3000);
				
		// close the browser 
		driver.quit();
	}

}