package basic_selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class shadowdom {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//shadworoot->open
	driver.get("https://demoapps.qspiders.com/ui/shadow?sublist=0");
		Thread.sleep(2000);
		SearchContext sh = driver.findElement(By.xpath("//form/div[1]")).getShadowRoot();
	Thread.sleep(2000);
		sh.findElement(By.cssSelector("input[type=\"text\"]")).sendKeys("dhanya");
		
//		driver.get("https://testautomationpractice.blogspot.com/");
//		SearchContext shad = driver.findElement(By.xpath("//h2[text()='ShadowDOM']")).getShadowRoot();
//	
//shad.findElement(By.cssSelector("//input[@type='text']")).sendKeys("dhanya");

	}

}
