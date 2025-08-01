package Select_class_handeling_dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Auto_suggestions_demo_web_shop {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser 
		
        // Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
	    // Set implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
		// Open a web page
		driver.get("https://demowebshop.tricentis.com/");
		
		// identify an element
		driver.findElement(By.name("q")).sendKeys("comp");
		
		// to fetch all the auto options
		List<WebElement> autooptions = driver.findElements(By.xpath("//a[@class='ui-corner-all']"));
		
		for (WebElement ele:autooptions) {
			System.out.println(ele.getText());
		}
		
		// identify a element
		driver.findElement(By.xpath("(//a[@class='ui-corner-all'])[3]")).click();
			
		//explicit wait time in millisecond
		Thread.sleep(3000);
						
		// close the browser 
		driver.quit();
	}

}
