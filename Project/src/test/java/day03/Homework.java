package day03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Homework {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new  ChromeDriver();
		driver.navigate().to("https://katalon-demo-cura.herokuapp.com/");
		driver.manage().window().maximize();
	
		driver.findElement(By.id("btn-make-appointment")).click();
		driver.findElement(By.name("username")).sendKeys("John Doe");
		driver.findElement(By.id("txt-password")).sendKeys("ThisIsNotAPassword");
		driver.findElement(By.id("btn-login")).click();
		
		WebElement val = driver.findElement(By.id("combo_facility"));
		Select AA =new Select(val);
		AA.selectByValue("Hongkong CURA Healthcare Center");
		
		driver.findElement(By.className("checkbox-inline")).click();
	   // driver.findElement(By.id("radio_program_medicare")).click();
		driver.findElement(By.id("radio_program_medicaid")).click();
		//driver.findElement(By.id("radio_program_none")).click();
		
		//driver.findElement(By.id("txt_visit_date")).click();
		driver.findElement(By.id("txt_visit_date")).sendKeys("18/11/2026");
		
		//driver.findElement(By.id("txt_comment")).click();
		driver.findElement(By.id("txt_comment")).sendKeys("Ahmad");
		driver.findElement(By.id("btn-book-appointment")).click();
		
		
		
	}

}
