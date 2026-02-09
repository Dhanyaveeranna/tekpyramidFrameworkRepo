package shadow_dom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class shadow_open_root {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://testautomationpractice.blogspot.com/");
		 SearchContext stf = driver.findElement(By.xpath("//div[contains(@id,'shadow_host')]")).getShadowRoot();
		System.out.println(stf);
		stf.findElement(By.cssSelector("input[type='text']")).sendKeys("dhanya");
	}

}
