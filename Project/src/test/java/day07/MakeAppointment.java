package day07;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MakeAppointment {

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
		public void testcasetwo() {
			driver.findElement(By.id("txt-username")).sendKeys("John Doe");
			driver.findElement(By.id("txt-password")).sendKeys("ThisIsNotAPassword");
			driver.findElement(By.name("btn-login")).click();
			String actual = driver.findElement(By.tagName("h2")).getText();
			Assert.assertEquals(actual,"Make Appointment","page is not displayed");
			System.out.println("Test passed");
		}
		public void testcasethree() {
			
			WebElement Facility = driver.findElement(By.xpath("//select[@id='combo_facility']"));
			Select aa=new Select(Facility);
			aa.selectByValue("Hongkong CURA Healthcare Center");
			driver.findElement(By.xpath("//input[@type='checkbox']")).click();
			driver.findElement(By.xpath("//input[@id='radio_program_none']")).click();
			driver.findElement(By.xpath("//input[@id='txt_visit_date']")).sendKeys("15/12/2026");
			driver.findElement(By.xpath("//textarea[contains(@class, 'form-control')]")).sendKeys("AHMAD_ALZABEN");
			driver.findElement(By.xpath("//button[contains(@type, 'submit')]")).click();
			String text = driver.findElement(By.tagName("h2")).getText();
			Assert.assertEquals(text,"Appointment Confirmation","page is not displayed");
			System.out.println("Test passed");
		}
		
		@AfterMethod
		public void tearDown() {
			
			driver.quit();
		}

	}


