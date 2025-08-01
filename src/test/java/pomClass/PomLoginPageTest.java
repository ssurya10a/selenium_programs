package pomClass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PomLoginPageTest {
	public static void main(String[] args) {
		
		//Launch the Browser
		WebDriver driver=new ChromeDriver();
		
		//Maximize the Browser
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Enter the URL
		driver.get("https://www.facebook.com/");
		FbLoginPage l= new FbLoginPage(driver);
		l.getUn("krish");
		
		driver.navigate().refresh();
		
		l.getUn("Krishna");
		l.getPwsd("krish@123");
		l.getLoginbtn();
		
		driver.quit();
	}
}
