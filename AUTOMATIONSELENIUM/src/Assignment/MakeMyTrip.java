package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MakeMyTrip {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
		
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
		
		String title = driver.getTitle();
		//Thread.sleep(10000);
		String source = driver.getPageSource();
		
		Thread.sleep(2000);
		
		
		driver.close();
	}

}
