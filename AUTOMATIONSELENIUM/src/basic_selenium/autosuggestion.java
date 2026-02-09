package basic_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class autosuggestion {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//input[contains(@class,'lNPl8b')]")).sendKeys("computer");
		Thread.sleep(2000);
		
		
		
		//incase if autosuggestion ur nt able to inspect->go to source->pause->inspect
		
		
		
		
		
		driver.findElement(By.xpath("(//a[contains(@class,'Q4gOLj')])[4]")).click();
		driver.findElement(By.xpath("//*[name()='svg'][@viewBox='0 0 24 24']"));
	}

}
