package take_Screen_Short_As;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Take_Screen_Short_Using_WebDriver {
	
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
		
		//  step 1 :- take screen short with the web driver
		TakesScreenshot ts = (TakesScreenshot)driver;
		
		// step 2 :- Capature  the screenshort and store it in temp file
		File src = ts.getScreenshotAs(OutputType.FILE);
		
		// step 3 :- Create a new file
		File dest = new File("./Screenshort/amazon.png");
		
		// step 4 :- copy the ss to new empty file
		FileUtils.copyFile(src, dest);
		
		//explicit wait time in millisecond
		Thread.sleep(3000);		
		
		// close the browser 
		driver.quit();
		
	}

}
