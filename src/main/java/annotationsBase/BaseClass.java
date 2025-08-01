package annotationsBase;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseClass {

	public WebDriver driver = null;

	@BeforeSuite
	public void connectToDB() {
		Reporter.log("Connected to Database After Suite", true);
	}

	@AfterSuite
	public void closeConnectionToDB() {
		Reporter.log("Dissconnect from Database After Suite", true);
	}

	@BeforeTest
	public void parallelExe() {
		Reporter.log("Parallel Exe Before Test", true);
	}

	@AfterTest
	public void closeParallelExe() {
		Reporter.log("Closeing the Parallel Exe After Test", true);
	}

	@BeforeClass
	public void launtchTheBrowser() {

		// Initialize the ChromeDriver
		driver = new ChromeDriver();

		// Maximize the browser window
		driver.manage().window().maximize();

		// Set implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		// Open a web page
		driver.get("https://www.facebook.com/");

		Reporter.log("Launtching The Browser Before Class", true);
	}

	@AfterClass
	public void closeingTheBrowser() {

		// Close the browser
		driver.quit();

		Reporter.log("Closeing The Browser After Class", true);
	}

	@BeforeMethod
	public void login() {
		
		// Login
		driver.findElement(By.id("email")).sendKeys("surya");
		driver.findElement(By.id("pass")).sendKeys("sena");
		driver.findElement(By.id("login")).click();
		
		Reporter.log("Login Before Method", true);
	}

	@AfterMethod
	public void logout() {
		Reporter.log("Logout After Class", true);
	}
}
