package selenium;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnSwitchTo {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://shoppersstack.com/products_page/46");
		Thread.sleep(20000);
		driver.findElement(By.id("compare")).click();
		
		Set<String> AllwindowIds = driver.getWindowHandles();
		//System.out.println( AllwindowIds);
		for(String id:AllwindowIds)
		{
			System.out.println(id);
			driver.switchTo().window(id);
			String url = driver.getCurrentUrl();
			if(url.contains("flipkart")) {
				break;
			}
		}
		driver.close();
	}
}


