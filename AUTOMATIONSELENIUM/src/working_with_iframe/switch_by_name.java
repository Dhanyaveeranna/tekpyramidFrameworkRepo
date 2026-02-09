package working_with_iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class switch_by_name {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/HP/OneDrive/Desktop/switchingiframe.html");
		
		driver.switchTo().frame("frame1");
		driver.findElement(By.xpath("//a[contains(@class,'ico-register')]")).click();
		driver.switchTo().defaultContent();
		driver.findElement(By.xpath("//a[contains(text(),'GOOGLE')]")).click();
	}

}
