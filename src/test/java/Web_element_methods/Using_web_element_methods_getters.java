package Web_element_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_web_element_methods_getters {
	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws InterruptedException {
		
		//launch the browser 
			
        // Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
		// Open a web page
		driver.get("https://demowebshop.tricentis.com/");
		
		// fetch text from web page
		WebElement shop = driver.findElement(By.partialLinkText("Shopping cart"));
		
		// fetch and print text
		System.out.println("text :- " + shop.getText());
		
		// fetch and print attribute
		System.out.println("attribute :- " + shop.getAttribute("class"));
		
		// fetch and print tag name
		System.out.println("tagname :- " + shop.getTagName());
		
		// fetch and print size
		System.out.println("size :- " + shop.getSize());
		
		// fetch and print location
		System.out.println("location :- " + shop.getLocation());
		
		// fetch and print width
		System.out.println("width :- " + shop.getRect().getWidth());
		
		// fetch and print css value
		System.out.println("css value :- " +shop.getCssValue("color"));
		
		//explicit wait time in millisecond
		Thread.sleep(3000);
				
		// close the browser 
		driver.quit();
	}
}
