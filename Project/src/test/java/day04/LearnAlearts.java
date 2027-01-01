package day04;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LearnAlearts {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new  ChromeDriver();
		driver.navigate().to("https://demo.automationtesting.in/Alerts.html");
		driver.manage().window().maximize();
		
		WebDriverWait wait = new WebDriverWait(
	            driver, Duration.ofSeconds(10));
/*		
		WebDriverWait wait = new WebDriverWait(
	            driver, Duration.ofSeconds(10)
	        );

	        // Locate and click the button that displays the Simple Alert
	        wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//button[contains(@onclick,'alertbox')]")
	        )).click();

	        // Switch to the alert
	        // Selenium needs to switch from the webpage to the alert
	        String text = driver.switchTo().alert().getText();
	        System.out.println(text);
	        driver.switchTo().alert().accept();
		*/
		/*
		 wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Alert with OK & Cancel"))).click();
		 wait.until(ExpectedConditions.elementToBeClickable(By.id("CancelTab"))).click();
		 driver.switchTo().alert().dismiss();
		 */
		
		
		// driver.findElement(By.id("CancelTab")).click();

	
		
		
		
		
		//simple allert
		//driver.findElement(By.xpath("//button[@onclick='alertbox()']")).click();
		//driver.findElement(By.id("OKTab")).click();
		//driver.findElement(By.xpath("//button[@class='btn btn-danger']")).click();
		//driver.findElement(By.xpath("//div[@id='OKTab']//button")).click();

	}

}
