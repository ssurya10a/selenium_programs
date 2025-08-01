package pomClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FbLoginPage {
	
	// declare the element 
	
	@FindBy(xpath = "//h2")
	private WebElement header;
	
	@FindBy(id = "email")
	private WebElement un;
	
	@FindBy(id = "pass")
	private WebElement pswd;
	
	@FindBy(name = "login")
	private WebElement loginbtn;
	
	@FindBy(linkText = "Forgotten password?")
	private WebElement fgtpwd;
	
	// Initializing the elements
	
	public FbLoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	// Utilizing the elements
	public String getHeader() {
		return header.getText();
	}
	
	public void getUn(String user) {
		un.sendKeys(user);
	}
	
	public void getPwsd(String pass) {
		pswd.sendKeys(pass);
	}
	
	public void getLoginbtn() {
		loginbtn.click();
	}
	
	public void getfgtpwd() {
		fgtpwd.click();
	}
	
}