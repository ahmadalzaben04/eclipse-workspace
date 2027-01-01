package day07;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestNg {
     ChromeDriver driver;
		
		@BeforeMethod
		public void setup()  {

		driver = new  ChromeDriver();
		driver.navigate().to("https://katalon-demo-cura.herokuapp.com/");
		driver.manage().window().maximize();
	
		driver.findElement(By.id("btn-make-appointment")).click();
		

	}
	@Test
	public void testcaseone() {
		driver.findElement(By.id("btn-make-appointment")).click();
	String actualText = driver.findElement(By.tagName("h2")).getText();
	Assert.assertEquals(actualText,"Login","Login page is not displayed");
	System.out.println("Test passed");
		
		
	}
	@Test
	public void testcasetwo() {
		driver.findElement(By.id("txt-username")).sendKeys("John Doe");
		driver.findElement(By.id("txt-password")).sendKeys("ThisIsNotAPassword");
		driver.findElement(By.name("btn-login")).click();
		String actual = driver.findElement(By.tagName("h2")).getText();
		Assert.assertEquals(actual,"Make Appointment","page is not displayed");
		System.out.println("Test passed");
	}
	
	
	@AfterMethod
	public void tearDown() {
		
		driver.quit();
	}

}
