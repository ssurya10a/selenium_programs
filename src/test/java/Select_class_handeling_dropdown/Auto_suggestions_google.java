package Select_class_handeling_dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Auto_suggestions_google {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser 
		
        // Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
	    // Set implicit wait
        driver.manage().timeouts().implicitlyWait( Duration.ofSeconds(10));
        
		// Open a web page
		driver.get("https://www.google.co.in/");
		
		// identify an element
		driver.findElement(By.name("q")).sendKeys("victus");
		
		// to fetch all the auto options
		List<WebElement> autooptions = driver.findElements(By.xpath("//span[text()='victus']"));
		
		for (WebElement ele:autooptions) {
			System.out.println(ele.getText());
		}
		
		// identify a element
		driver.findElement(By.xpath("(//span[text()='victus'])[3]")).click();
			
		//explicit wait time in millisecond
		Thread.sleep(3000);
						
		// close the browser 
		driver.quit();				
	}		

}
