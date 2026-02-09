package basic_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowhandles2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://shoppersstack.com/");
		Thread.sleep(2000);
		
//		String pid = driver.getWindowHandle();
//		System.out.println(pid);
		
		driver.findElement(By.xpath("//a[contains(@id,'kids')]")).click();
		Thread.sleep(2000);
		//driver.findElement(By.xpath("//span[contains(text(),'allen solly')]")).click();
	}
}
