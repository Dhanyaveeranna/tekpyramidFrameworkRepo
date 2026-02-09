package basic_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		//driver.get("https://demowebshop.tricentis.com/register");
		//driver.get("https://shoppersstack.com/women");
		driver.get("https://www.flipkart.com/search?sid=tyy%2C4io&otracker=CLP_Filters&p%5B%5D=facets.brand%255B%255D%3DApple");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		//attribute 
		//driver.findElement(By.xpath("//a[@class='ico-register']")).click();1)
		//driver.findElement(By.xpath("//a[@class='ico-login']")).click();2)
		//driver.findElement(By.xpath("(//input[@type='button'])[2]")).click();->dought
		
		//text attribute
		//driver.findElement(By.xpath("//a[text()='Register']")).click();
		//driver.findElement(By.xpath("//a[text()='Log in']")).click();
		
		
		//contains() method
		//driver.findElement(By.xpath("//input[contains(@id,'small-searchterms')]")).sendKeys("dhanya");
		//driver.findElement(By.xpath("(//a[contains(text(),'Computers')])[1]")).click();
		
		//starts-with
		//driver.findElement(By.xpath("//a[starts-with(text(),'Digital downloads')]")).click();1
		//driver.findElement(By.xpath("//span[starts-with(@class,'cart')]")).click();2
		
		//relative xpath with combination of av and an(and/or)
		//input[@id='newsletter-subscribe-button' and @value='Subscribe']->nt wrkng
		
		
		
		//ancestor technique
		//div[contains(text(),'Google Pixel 10 (Frost, 256 GB)')]/descendent::div[contains(text(),'₹')]
		
		driver.findElement(By.xpath("//div[contains(text(),'Google Pixel 10 (Frost, 256 GB)')]/../..//div[contains(text(),'₹') and @class='hZ3P6w DeU9vF']")).click();
		
		
		
	}

}
