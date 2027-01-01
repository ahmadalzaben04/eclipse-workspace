package day04;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Homework {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.navigate().to("https://jo.opensooq.com/en");
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		/*
		//A bar at the top
		driver.findElement(By.xpath("//div[contains(@class, 'cursor-pointer')]")).click();
		driver.findElement(By.xpath("//button[contains(@class, 'flex items-center gap-2 pointer text-sm')]")).click();
		driver.findElement(By.xpath("//a[contains(@href, '/en/autos')]")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[contains(@href, '/en/real-estate')]")).click();
		driver.navigate().back();
		
		driver.findElement(By.xpath("//a[contains(@href, '/en/jobs') and contains(@class, 'text-black')]")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[contains(@href, '/en/services-landing')]")).click();
		driver.navigate().back();
        driver.findElement(By.xpath("//a[contains(@href, '/en/support/contact-us')]")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//div[contains(@class, 'flex items-center gap-2.5 text-base')]")).click();
		driver.findElement(By.xpath("//img[contains(@alt, 'OpenSooq - السوق المفتوح')]")).click();
		driver.findElement(By.xpath("//input[contains(@id, 'search')]")).sendKeys("car");
		driver.findElement(By.xpath("//button[contains(@id, 'top_search_button')]")).click();
		driver.navigate().back();
		 */
		
		
     	driver.findElement(By.xpath("//button[contains(@class, 'heartPadding relative noRipple text-xs p-2')]")).click();
	    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(@class, 'shadow-sso-box iconClose flex items-center justify-center')]"))).click();
		//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(@class, 'myPadding relative')]"))).click();

		driver.findElement(By.xpath("//button[contains(@class, 'myPadding relative')]")).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(@class, 'myPadding relative')]"))).click();
		
		/*
		driver.findElement(By.xpath("//img[contains(@alt, 'OpenSooq')and contains(@class, 'block cursor-pointer w-full')]")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[contains(@class, 'flex items-center gap-2 font-bold text-2xl')]")).click();
		driver.navigate().back();
		
		driver.findElement(By.xpath("//a[@href='/en/offers']")).click();
	    driver.navigate().back();
		driver.findElement(By.xpath("//a[@href='/en/shops']")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[@data-id='Autos_2']")).click();
		driver.navigate().back();
		
		 
		driver.findElement(By.xpath("//a[@data-id='Motorcycles_3']")).click();
		driver.navigate().back();
		
		driver.findElement(By.xpath("//a[@data-id='Buy_4']")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[@data-id='Rent_5']")).click();
		driver.navigate().back();
		
		driver.findElement(By.xpath("//a[@data-id='Home & Garden_6']")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[@data-id='Services_7']")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[@data-id='Businesses & Equipment_8']")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[@data-id='Phones & Tablets_9']")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[@data-id='Computers & Laptops_10']")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[@data-id='Gaming & Toys_11']")).click();
		driver.navigate().back();
		
		driver.findElement(By.xpath("//a[@data-id='Electronics_12']")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[@data-id='Household Appliances_13']")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[@data-id='Sports & Fitness_14']")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[@data-id='Job Vacancies_15']")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[@data-id='Job Seekers_16']")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[@data-id='Education & Training_17']")).click();
		driver.navigate().back();
		
		driver.findElement(By.xpath("//a[@data-id='Pets & Accessories_18']")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[@data-id='Fashion & Kids_19']")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[@data-id='Beauty & Health_20']")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[@data-id='Leisure & Collectibles_21']")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[@data-id='Food_22']")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[@data-id='AllCategories_23']")).click();
		driver.navigate().back();
		
		driver.findElement(By.xpath("//div[@data-id='reviews_24']")).click();
		//driver.navigate().back();
		driver.findElement(By.xpath("//div[@data-id='SellNow_25']")).click();
		driver.navigate().back();
		
	driver.close();
		*/
		
		
		
	}

}
