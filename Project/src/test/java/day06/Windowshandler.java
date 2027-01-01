package day06;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Windowshandler {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new  ChromeDriver();
		driver.navigate().to("https://www.w3schools.com/js/js_popup.asp");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.linkText("Try it Yourself »")).click();
		
	    //System.out.println(driver.getTitle());
		//System.out.println(driver.getCurrentUrl());
		//getwindowHandle: return current/active widow reffrence id
		//getwindowHandles:return all ref window
		
		//String fwin = driver.getWindowHandle();
		//System.out.println(fwin);
		
		Set<String> allwind = driver.getWindowHandles();
		List <String> ls=new ArrayList<String>(allwind);
		//System.out.println(allwind);
		driver.switchTo().window(ls.get(1));
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		
		
		
		
		
	}

}
