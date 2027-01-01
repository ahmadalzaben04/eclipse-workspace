package day04;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LearnXpath {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new  ChromeDriver();
		driver.navigate().to("https://katalon-demo-cura.herokuapp.com/");
		driver.manage().window().maximize();
		//1 xpath  
		
		//  (  //tagname[@attribute='value']  )
		driver.findElement(By.xpath("//a[@id='btn-make-appointment']")).click();
		
		//2
		
		// ( //tagname[text()='value']  )
		//driver.findElement(By.xpath("//a[text()='Make Appointment']")).click();
		
		//3
		
		//  (  //tagname[contains(@attribute, 'value')]
		//driver.findElement(By.xpath("//a[contains(@id, 'make')]")).click();
		
		//4
		
		//  ( //tagname[contains(text(), 'value')]
		//driver.findElement(By.xpath("//a[contains(text(), 'Appointment')]")).click();
      
	}

}
