package selenium;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebShop {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Facebook")).click();
		
		Set<String> AllwindowIds = driver.getWindowHandles();
		driver.findElement(By.id("compare")).click();
		String finalTitle = "  ";
		
		for(String id:AllwindowIds)
		{
			driver.switchTo().window(id);
			String title = driver.getTitle();
			
			if(title.contains("Facebook"))
			{
				finalTitle=title;
				
				break;
			}
			
			
		}
		
		System.out.println(finalTitle);
	driver.close();
		
		
	}

}
