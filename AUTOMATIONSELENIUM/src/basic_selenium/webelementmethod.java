package basic_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class webelementmethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		
		driver.get("https://demowebshop.tricentis.com/");
		
		//actions
		//driver.findElement(By.xpath("//a[contains(text(),'Register')]")).click();//1)click
		//driver.findElement(By.xpath("//input[contains(@id,'small-searchterms')]")).sendKeys("books");2)sendkeys
		//Thread.sleep(2000);
		//driver.findElement(By.xpath("//input[contains(@id,'small-searchterms')]")).clear();3)clear
		//Thread.sleep(2000);
		//driver.findElement(By.xpath("//input[contains(@type,'submit')]")).submit();4)submit
		
		//verification->returntype is boolean
//		if(driver.findElement(By.xpath("//input[contains(@id,'small-searchterms')]")).isEnabled())
//		{
//			driver.findElement(By.xpath("//input[contains(@id,'small-searchterms')]")).sendKeys("books");
//			
//		}//1)isenabled
		
//		if(driver.findElement(By.xpath("//input[contains(@id,'small-searchterms')]")).isDisplayed())
//		{
//			driver.findElement(By.xpath("//input[contains(@id,'small-searchterms')]")).sendKeys("computer");
//		}//2)isdisplayed
		
//		if(driver.findElement(By.id("pollanswers-1")).isSelected())
//		{
//			System.out.println("is selected");
//		}//3)isselected ->verify once
		
		
		
		//getters
//		String text = driver.findElement(By.xpath("//a[contains(text(),'Register')]")).getText();
//		System.out.println(text);//1)gettext
		
//		String attvalue = driver.findElement(By.id("small-searchterms")).getAttribute("value");
//		System.out.println(attvalue);//2)getattributevalue
//		
		
//		String font = driver.findElement(By.linkText("Register")).getCssValue("font-family");
//		System.out.println(font);//3)getcssvalue
		
	}

}
