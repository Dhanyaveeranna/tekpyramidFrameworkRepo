package alerthandling;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class confirmation_alert {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement src = driver.findElement(By.xpath("//button[contains(@id,'confirmBtn')]"));
		src.click();
		driver.switchTo().alert().dismiss();
		
	}

}
