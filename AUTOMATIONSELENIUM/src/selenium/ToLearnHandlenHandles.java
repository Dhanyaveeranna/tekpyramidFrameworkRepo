package selenium;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnHandlenHandles {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://shoppersstack.com/products_page/46");
		Thread.sleep(15000);
		//driver.get("https://www.flipkart.com/");
		
		//String windowId = driver.getWindowHandle();
		
		driver.findElement(By.id("compare")).click();
		Set<String> AllwindowId = driver.getWindowHandles();
		for(String id:AllwindowId)
		{
			System.out.println(id);
		}
		
		
		//System.out.println(AllwindowId);
		driver.quit(); 
	}

}
