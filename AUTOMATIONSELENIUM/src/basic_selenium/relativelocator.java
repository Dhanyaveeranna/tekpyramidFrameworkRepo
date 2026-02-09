package basic_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class relativelocator {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		
		//additional loators-above,below,torightof,toleftof,near
		
//		//toleftof
//		driver.findElement(RelativeLocator.with(By.tagName("input"))
//				.toLeftOf(By.xpath("//input[contains(@type,'submit')]"))).sendKeys("mobiles");
		
		//torightof
//		driver.findElement(By.xpath("//input[contains(@id,'small-searchterms')]")).sendKeys("mobiles");
//		driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(By.xpath("//input[contains(@id,'small-searchterms')]"))).click();
		
		
		//below
//		driver.findElement(RelativeLocator.with(By.id("pollanswers-2"))
//				.below(By.id("pollanswers-1"))).click();
		
		//above
//		driver.findElement(RelativeLocator.with(By.id("pollanswers-1"))
//				.above(By.id("pollanswers-2"))).click();
		
		
		//near
		driver.findElement(RelativeLocator.with(By.id("small-searchterms"))
				.near(By.xpath("//input[contains(@type,'submit')]"))).click();
	}

}
