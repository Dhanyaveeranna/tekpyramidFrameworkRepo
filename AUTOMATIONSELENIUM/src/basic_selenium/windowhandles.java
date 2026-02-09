package basic_selenium;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowhandles {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		
		//1)identify parent window
		String pid = driver.getWindowHandle();
		System.out.println(pid);
		Thread.sleep(2000);
		
		//2)execute the function which will open the child window
		driver.findElement(By.xpath("//a[contains(text(),'Facebook')]")).click();
		Thread.sleep(2000);
		
		Set<String> allid = driver.getWindowHandles();
		
		
		for(String s:allid)
		{
			driver.switchTo().window(s);
			if(driver.getTitle().contains("Facebook"))
			{
				Thread.sleep(2000);
				driver.findElement(By.xpath("(//input[contains(@name,'email')])[2]")).sendKeys("awd@gmail.com");
				driver.close();
				Thread.sleep(2000);
				
			}
		}
		driver.switchTo().window(pid);
		driver.findElement(By.xpath("//input[contains(@id,'small-searchterms')]")).sendKeys("mobiles");
		driver.findElement(By.xpath("//input[contains(@type,'submit')]")).submit();
	}

}
