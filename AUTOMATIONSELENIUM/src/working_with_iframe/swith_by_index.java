package working_with_iframe;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class swith_by_index {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/HP/OneDrive/Desktop/switchingiframe.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		//switch by index
		driver.switchTo().frame(0);
		
		driver.findElement(By.xpath("//input[contains(@id,'small-searchterms')]")).sendKeys("mobiles");
		driver.findElement(By.xpath("//input[contains(@type,'submit')]")).click();
		
		//switch  back to main page
		//driver.switchTo().defaultContent();
		driver.switchTo().parentFrame();
		driver.findElement(By.xpath("//a[contains(text(),'GOOGLE')]")).click();
		
		
		
		
	}

}
