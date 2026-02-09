package Assignment;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment4 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://shoppersstack.com/products_page/46");
		Thread.sleep(20000);
		
		Set<String> AllwindowIds = driver.getWindowHandles();
		driver.findElement(By.id("compare")).click();
		//for(String id:AllwindowIds)
		//{
		//	driver.switchTo().window(id);
		//	String url = driver.getCurrentUrl();
			
		//	if(url.contains("ebay"))
			//{
		//		break;
		//	}
		//}
		//Point position = driver.manage().window().getPosition();
		//System.out.println(position);
		
		for(String id:AllwindowIds)
		{
			driver.switchTo().window(id);
			String url = driver.getCurrentUrl();
			
			if(url.contains("amazon"))
			{
				break;
			}
		}
		Dimension dimension = driver.manage().window().getSize();
		System.out.println(dimension);
		
	}

}
