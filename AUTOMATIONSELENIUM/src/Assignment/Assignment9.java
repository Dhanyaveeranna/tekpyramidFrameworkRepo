package Assignment;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment9 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//input[contains(@placeholder,'Search for Products, Brands and More')]")).sendKeys("mobiles");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[contains(@title,'Search for Products, Brands and More')]")).click();
		
		//driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']/../..//button[@aria-label='Search for Products, Brands and More']")).sendKeys("mobiles");
		Thread.sleep(3000);
		//driver.findElement(By.xpath("//input[@value='mobiles']")).click();
		driver.findElement(By.xpath("//div[contains(text(),'POCO C71 (Cool Blue, 128 GB)')]/../..//div[text()='Bank Offer']")).click();
		Set<String> allwindowIds = driver.getWindowHandles();
		for(String id:allwindowIds)
		{
			driver.switchTo().window(id);
			String url = driver.getCurrentUrl();
			if(url.equals("https://www.flipkart.com/poco-c71-cool-blue-128-gb/p/itmfb10bdbf02c6e?pid=MOBHAFVJURDB9QYR&lid=LSTMOBHAFVJURDB9QYRYNBHTJ&marketplace=FLIPKART&q=mobiles&store=tyy%2F4io&srno=s_1_3&otracker=search&otracker1=search&fm=organic&iid=11771d7b-3980-48c6-bbf1-5974d1d7efd3.MOBHAFVJURDB9QYR.SEARCH&ppt=hp&ppn=homepage&ssid=fo7d9jjxxs0000001760109779667&qH=eb4af0bf07c16429"))
			{
				break;
			}
		}
		driver.findElement(By.xpath("//button[@type='button']")).click();
		
	}

	
}
