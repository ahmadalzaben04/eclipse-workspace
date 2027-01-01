package day04;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Homework2 {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new  ChromeDriver();
		driver.navigate().to("https://katalon-demo-cura.herokuapp.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.cssSelector("a#btn-make-appointment")).click();
		driver.findElement(By.cssSelector("input#txt-username")).sendKeys("John Doe");
		driver.findElement(By.cssSelector("input#txt-password")).sendKeys("ThisIsNotAPassword");
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		WebElement Facility = driver.findElement(By.xpath("//select[@id='combo_facility']"));
		Select aa=new Select(Facility);
		aa.selectByValue("Hongkong CURA Healthcare Center");
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		driver.findElement(By.xpath("//input[@id='radio_program_none']")).click();
		driver.findElement(By.xpath("//input[@id='txt_visit_date']")).sendKeys("15/12/2026");
		driver.findElement(By.xpath("//textarea[contains(@class, 'form-control')]")).sendKeys("AHMAD_ALZABEN");
		driver.findElement(By.xpath("//button[contains(@type, 'submit')]")).click();
		
		
		
		
		
		
	}

}
