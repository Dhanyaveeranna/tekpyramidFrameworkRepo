package handling_multiple_window;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class containsused {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.myntra.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		String pid = driver.getWindowHandle();
		System.out.println(pid);
		
		driver.findElement(By.xpath("//span[contains(@data-reactid,'1033')]")).click();
		Set<String> allid = driver.getWindowHandles();
		for(String s:allid)
		{
			driver.switchTo().window(s);
			if(driver.getTitle().contains("Wishlist"))
			{
				driver.findElement(By.xpath("//a[contains(@class,'wishlistLogin-button')]")).click();
				//driver.close();
				System.out.println(allid);
			
			}
		}
	}

}
