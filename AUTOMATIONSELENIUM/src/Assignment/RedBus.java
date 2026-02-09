package Assignment;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class RedBus {
	public static void main(String[] args) {
		
		WebDriver driver=new FirefoxDriver();
		
		driver.get("https://www.redbus.in/");
		String title = driver.getTitle();
		String url = driver.getCurrentUrl();
		String source = driver.getPageSource();
		
		
		System.out.println(source);
	}

}
