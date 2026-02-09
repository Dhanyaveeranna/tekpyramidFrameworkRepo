package Assignment;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment8 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[contains(text(),'Meta AI Articles')]")).click();
		//driver.get("https://www.meta.ai/pages/kia-telluride-top-features-suv-experience?utm_source=foa_web_footer");
		Set<String> allwindowids = driver.getWindowHandles();
		//driver.findElement(By.id("compare")).click();
		for(String id:allwindowids)
		{
			driver.switchTo().window(id);
			String url = driver.getCurrentUrl();
			if(url.contains("Meta AI Articles"))
		{
				//System.out.println("url");
				break;
			}
			//System.out.println("url");
		}
		List<WebElement> alllinks = driver.findElements(By.tagName("img"));
		System.out.println(alllinks.size());
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[text()='Create']")).click();
		//Thread.sleep(3000);
		//driver.findElement(By.xpath("//h2[text()='Get more from Meta AI']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//h2[text()='Get more from Meta AI']/../..//span[text()='Log in']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[text()='Continue with email address']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@inputmode='email']")).sendKeys("dhanya@gmail.com");
		driver.findElement(By.xpath("//span[text()='Next']")).click();
	}

}
