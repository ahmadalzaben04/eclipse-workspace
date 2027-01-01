package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	WebDriver driver;
	
	By username=By.id("txt-username");
	By password=By.id("txt-password");
	By loginButton=By.id("btn-login");
	
	public LoginPage(WebDriver driver) {
	    this.driver = driver;
	}
	
	public void enterusername(String name) {
		driver.findElement(username).sendKeys(name);
	}
	public void enterpassword(String Password) {
		driver.findElement(password).sendKeys(Password);
	}
	public void clickLogin() {
		driver.findElement(loginButton).click();
	}
}
