package Select_class_handeling_dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Static_single_select_methods {
	public static void main(String[] args) throws InterruptedException {
//launch the browser 
		
        // Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
	    // Set implicit wait
        driver.manage().timeouts().implicitlyWait( Duration.ofSeconds(10));
        
		// Open a web page
		driver.get("https://www.amazon.in/");
		
		// identify dropdown
		WebElement dd = driver.findElement(By.id("searchDropdownBox"));
		
		// create an object of select class 
		Select s = new Select(dd);
		
		// select an option using index position
		s.selectByIndex(7);
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		// select an option by visible text 
		s.selectByVisibleText("Amazon Fashion");
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		// select an option by value
		s.selectByValue("search-alias=electronics");
		
		// to fetch all the options
		List<WebElement> list = s.getOptions();
		
		for(WebElement ele:list) {
			System.out.println("ALL THE OPCTIONS AVAIABLE" + ele.getText());
		}
				
		// to fetch all the selected options
		List<WebElement> selectedoptions = s.getAllSelectedOptions();
		
		for(WebElement ele:selectedoptions ) {
			System.out.println("SELECTED OPCTIONS" + ele.getText());
		}


		// to get first selected options
		System.out.println("First selected :- " + s.getFirstSelectedOption().getText());

		//explicit wait time in millisecond
		Thread.sleep(3000);
						
		// close the browser 
		driver.quit();
	}

}
