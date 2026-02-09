package webdrivermethods;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowhandles {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		String pid = driver.getWindowHandle();
		System.out.println(pid);
		
		WebElement stf = driver.findElement(By.xpath("//a[contains(text(),'Facebook')]"));
		stf.click();
		Set<String> allid = driver.getWindowHandles();
		for(String s:allid)
		{
			driver.switchTo().window(s);
			String title = driver.getTitle();
			System.out.println(title);
		}
		
	}

}
