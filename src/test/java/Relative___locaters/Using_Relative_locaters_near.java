package Relative___locaters;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Using_Relative_locaters_near {
public static void main(String[] args) throws InterruptedException {
		
		//launch the browser 
			
		// Initialize the ChromeDriver
		WebDriver driver = new EdgeDriver();
			
		// Maximize the browser window
		driver.manage().window().maximize();
			
		// Open a web page
		driver.get("https://www.amazon.in/");
		
		// identify todaydeals link
		WebElement todaydeals = driver.findElement(By.linkText("Today's Deals"));
			
		// using todaysdeals click on mobiles link 
		driver.findElement(RelativeLocator.with(By.tagName("a")).toRightOf(todaydeals)).click();
			
		//navigate to previous webpage
		driver.navigate().back();
			
		// identify todaydeals link again
		WebElement todays = driver.findElement(By.linkText("Today's Deals"));

		// using todays click on bestseller link
		driver.findElement(RelativeLocator.with(By.tagName("a")).toLeftOf(todays)).click();
		
		// identify search icon
		WebElement searchicon = driver.findElement(By.id("nav-search-submit-button"));
		
		driver.findElement(RelativeLocator.with(By.tagName("a")).near(searchicon)).click();
		
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
		
		// to completely shut down the browser and WebDriver session
		driver.quit();
		
	}	
}
