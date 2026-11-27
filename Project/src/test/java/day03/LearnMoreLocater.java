package day03;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LearnMoreLocater {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://katalon-demo-cura.herokuapp.com/");
		//driver.findElement(By.linkText("info@katalon.com")).click();
		//Ex:info@katalon4646657.com
		//driver.findElement(By.partialLinkText("info@katalon")).click();
		driver.findElement(By.id("btn-make-appointment")).click();
		String title = driver.findElement(By.tagName("h2")).getText();
		System.out.println(title);
		//driver.close();

	}

}
