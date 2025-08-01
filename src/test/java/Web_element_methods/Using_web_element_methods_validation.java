package Web_element_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_web_element_methods_validation {
	public static void main(String[] args) throws InterruptedException {
		
		//launch the browser 
			
        // Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
		// Open a web page
		driver.get("https://demowebshop.tricentis.com/");
		
		WebElement shop = driver.findElement(By.xpath("//input[@id='pollanswers-1']"));
		
		// to check element is displayed
		if(shop.isDisplayed()) {
			shop.click();
			System.out.println("Excellent is displayed");
		}
		else {
			System.out.println("Excellent is not displayed");
		}
		
		// to check element is selected
		if(shop.isSelected()) {
			System.out.println("Excellent is selected");
		}
		else {
			System.out.println("Excellent is not selected");
		}
		
		WebElement subscribetf = driver.findElement(By.xpath("//input[@id='newsletter-email']"));
		
		// to check element is enabled
		if(subscribetf.isEnabled()) {
			System.out.println("subscribe text field is enableed");
		}
		else {
			System.out.println("subscribe text field is not enableed");
		}
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
						
		// close the browser 
		driver.quit();
	}

}
