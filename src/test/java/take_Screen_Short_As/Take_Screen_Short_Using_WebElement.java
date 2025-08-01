package take_Screen_Short_As;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Take_Screen_Short_Using_WebElement {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		//launch the browser 
				
        // Initialize the ChromeDriver
		WebDriver driver = new EdgeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
	    // Set implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
		// Navigate to a web page
		driver.get("https://www.flipkart.com/#");
		
		// find a element
		WebElement Flipkart = driver.findElement(By.xpath("//img[@title='Flipkart']"));
		
		//  step 1 :- capture the screen sort of the element
		File src = Flipkart.getScreenshotAs(OutputType.FILE);
		
		// step 2 :- Create a new file
		File dest = new File("./Screenshort/Flipcart.png");
		  
		// step 3 :- copy the Screen short to new empty file
		FileUtils.copyFile(src, dest); 	
		
		//explicit wait time in millisecond
		Thread.sleep(3000);		
		
		// close the browser 
		driver.quit();
		
	}
}
