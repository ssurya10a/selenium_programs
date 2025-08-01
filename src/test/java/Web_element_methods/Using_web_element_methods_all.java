package Web_element_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_web_element_methods_all {
	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws InterruptedException {
		//launch the browser 
		
        // Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
		// Open a web page
		driver.get("https://www.flipkart.com/");
		
		// identify search text field
		WebElement search = driver.findElement(By.name("q"));
		
		//web elements action method 
		
		// enter text in search text field
		search.sendKeys("computers");
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
				
		// clear text in search text field
		search.clear();
		
		// enter text in search text field
		search.sendKeys("victus");
		
		// submit the text
		search.submit();
		
		// click on login button
		WebElement Corei5 = driver.findElement(By.className("XqNaEv"));
				
		Corei5.click();
		
		// web element getters method
		
		// identify a product
		WebElement product = driver.findElement(By.xpath("(//div[@class='KzDlHZ'])[3]"));

		//explicit wait time in millisecond
		Thread.sleep(3000);
				
		// scroll till element is visible 
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", product);
		
		// fetch and print text
		System.out.println("text :- " + product.getText());
		
		// fetch and print attribute
		System.out.println("attribute :- " + product.getAttribute("class"));
				
		// fetch and print tag name
		System.out.println("tagname :- " + product.getTagName());
				
		// fetch and print size
		System.out.println("size :- " + product.getSize());
				
		// fetch and print location
		System.out.println("location :- " + product.getLocation());
			
		// fetch and print width
		System.out.println("width :- " + product.getRect().getWidth());
				
		// fetch and print css value
		System.out.println("css value :- " +product.getCssValue("color"));
		
		// web element validation method
		
		WebElement Corei7 = driver.findElement(By.xpath("(//div[@class='ewzVkT _3DvUAf'])[2]"));
		
		// to check element is displayed
		if(Corei7.isDisplayed()) {
			System.out.println("Corei7 checkbox is displayed");
		}
		else {
			System.out.println("Corei7 checkbox is not displayed");
		}
			
		
		// to check element is selected
		if(Corei7.isSelected()) {
			System.out.println("Core i7 is selected");
		}
		else {
			System.out.println("Core i7 is not selected");
		}
					
		// to check element is enabled
		if(Corei7.isEnabled()) {
			System.out.println("Core i7 check box is enableed");
		}
		else {
			System.out.println("Core i7 check box is not enableed");
		}
		
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
				
		// close the browser 
		driver.quit();
		
	}
}