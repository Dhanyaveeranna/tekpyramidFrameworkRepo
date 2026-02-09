package Assignment;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Myntra {
	
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.myntra.com/");
		
		String url = driver.getCurrentUrl();
		
		String title = driver.getTitle();
		
		String source = driver.getPageSource();
		
		System.out.println(url);
		System.out.println(title);
		System.out.println(source);
	}

}
