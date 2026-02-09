package Assignmenttek;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowhandles {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		
		String pid = driver.getWindowHandle();
		System.out.println();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(@class,'ico-register')]")).click();
		
		Set<String> allid = driver.getWindowHandles();
		for(String s:allid)
		{
			driver.switchTo().window(s);
			if(driver.getTitle().contains("Register"))
			{
				driver.findElement(By.xpath("//input[contains(@id,'FirstName')]")).sendKeys("dhanya");
				driver.close();
				
			}
		}
	}

}
