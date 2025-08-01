package data_Driven_Testing;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreatingNewTabAndWindow {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//Launch the Browser
		WebDriver driver = new ChromeDriver();

        // Maximize the browser window
        driver.manage().window().maximize();

        // Set implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        //Navigate to URL
        driver.get("https://www.facebook.com/");
        
        //create new window
        driver.switchTo().newWindow(WindowType.WINDOW);
        Thread.sleep(3000);
        
        //Create new Tab
        driver.switchTo().newWindow(WindowType.TAB);
        Thread.sleep(3000);
        
        //Close the Browser
        driver.quit();
        
        
	}

}