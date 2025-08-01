package Select_class_handeling_dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Static_multi_select_methods {
	public static void main(String[] args) throws InterruptedException {
//launch the browser 
		
        // Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
	    // Set implicit wait
        driver.manage().timeouts().implicitlyWait( Duration.ofSeconds(10));
        
		// Open a web page
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		
		// identify dropdown and click on element
		driver.findElement(By.linkText("Dropdown")).click();
		
		// identify multi select element and click on the element 
		driver.findElement(By.linkText("Multi Select")).click();
		
		// identify dropdown
		WebElement dd = driver.findElement(By.id("select-multiple-native"));
		
		// create an object of select class 
		Select s = new Select(dd);
		
		// select an option using index position
		s.selectByIndex(7);
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		// select an option by visible text 
		s.selectByVisibleText("Jeans");
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		// to get first selected options
		System.out.println("First selected :- " + s.getFirstSelectedOption().getText());

		//explicit wait time in millisecond
		Thread.sleep(3000);
				
		// select an option by value
		s.selectByValue("Hiking Boots");
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		 
		// deselect an option by value
		s.selectByIndex(1);
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		// to fetch all the selected options
		List<WebElement> selectedoptions = s.getAllSelectedOptions();
		
		for(WebElement ele:selectedoptions ) {
			System.out.println("SELECTED OPCTIONS :- " + ele.getText());
		}
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		// deselect an option by value
		s.deSelectByContainsVisibleText("Hiking Boots");
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		// deselect an option by value
		s.deselectByValue("Jeans");
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		// deselect all the options
		s.deselectAll();	
		
		// fetch all the options
		List<WebElement> alloptions = s.getOptions();
		
		// print all options		
		for(WebElement ele:alloptions) {
			System.out.println("ALL THE OPCTIONS AVAIABLE :- " + ele.getText());
		}
			
		//explicit wait time in millisecond
		Thread.sleep(3000);
						
		// close the browser 
		driver.quit();
	}

}
