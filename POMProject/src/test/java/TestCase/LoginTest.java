package TestCase;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.HomePage;
import Pages.LoginPage;

import io.qameta.allure.testng.AllureTestNg;
import org.testng.annotations.Listeners;

@Listeners({AllureTestNg.class})
public class LoginTest extends BaseTest{
	
	
	@Test
	public void testlogin() {
		HomePage home=new HomePage(driver);
		LoginPage page=new LoginPage(driver);
	home.clickMakeAppointment();
	
	
	page.enterusername("John Doe");
	page.enterpassword("ThisIsNotAPassword");
	page.clickLogin();
	
	String tt = driver.findElement(By.tagName("h2")).getText();
	Assert.assertEquals(tt, "Make Appointment","unavailable");
	System.out.println("available");
	
	
	}
	@Test
	public void testinvaled() {
		HomePage home=new HomePage(driver);
		LoginPage page=new LoginPage(driver);
		page.enterusername("ahmad");
		page.enterpassword("ThisIsNotAPassword");
		page.clickLogin();
		String tt = driver.findElement(By.xpath("//p[text()=\"Login failed! Please ensure the username and password are valid.\"]")).getText();
		Assert.assertEquals(tt, "Login failed! Please ensure the username and password are valid.","available");
		System.out.println("available");
	}
}
