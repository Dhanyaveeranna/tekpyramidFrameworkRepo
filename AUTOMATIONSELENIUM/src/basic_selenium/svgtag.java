package basic_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class svgtag {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//input[contains(@class,'lNPl8b')]")).sendKeys("mobiles");
		driver.findElement(By.xpath("//*[name()='svg'][@viewBox='0 0 24 24']")).click();
	}

}
