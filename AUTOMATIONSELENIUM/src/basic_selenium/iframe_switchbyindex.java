package basic_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class iframe_switchbyindex {
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/HP/OneDrive/Desktop/switchingiframe.html");
		Thread.sleep(2000);
//		driver.switchTo().frame(0);
//		driver.findElement(By.xpath("//input[contains(@id,'small-searchterms')]")).sendKeys("computer");
//		driver.findElement(By.xpath("//input[contains(@type,'submit')]")).click();
//		driver.switchTo().defaultContent();
//		driver.findElement(By.xpath("//a[contains(text(),'GOOGLE')]")).click();
//		
		
		//switch by name
		
//		driver.switchTo().frame("frame1");
//		driver.findElement(By.xpath("//input[contains(@id,'small-searchterms')]")).sendKeys("computer");
//		driver.findElement(By.xpath("//input[contains(@type,'submit')]")).click();
		
		
		//switch by webelement
		driver.switchTo().frame(driver.findElement(By.id("fr1")));
		driver.findElement(By.xpath("//input[contains(@id,'small-searchterms')]")).sendKeys("computer");
	driver.findElement(By.xpath("//input[contains(@type,'submit')]")).click();
		
		
		
		
	}

}
