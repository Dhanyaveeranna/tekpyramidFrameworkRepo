package handling_multiple_window;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class handling {
	public static void main(String[] args) {
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--disable-notifications");
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://www.myntra.com/");
		
		String pid = driver.getWindowHandle();
		System.out.println(pid);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//driver.findElement(By.xpath("//a[contains(@data-group,'kids')]")).click();
		driver.findElement(By.xpath("//span[contains(@data-reactid,'1033')]")).click();
		Set<String> allid = driver.getWindowHandles();
		for(String s:allid){
			{
				driver.switchTo().window(pid);
				String title = driver.getTitle();
				System.out.println(title);
			}
		}
		
	}

}
