package webdrivermethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class titles {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		//get(string)
		driver.get("https://demowebshop.tricentis.com/");
		//gettitle
		String title = driver.getTitle();
		System.out.println(title);
		//geturl
		String url = driver.getCurrentUrl();
		System.out.println(url);
		//src code
		String src = driver.getPageSource();
		//System.out.println(src);
		//getwindow handle
		String pid = driver.getWindowHandle();
		System.out.println(pid);
		//navigate->nativigation
		driver.navigate().back();
		driver.navigate().refresh();
		//driver.navigate().forward();
		//manage->options
		driver.manage().window().maximize();
//		driver.manage().window().minimize();
//		driver.manage().window().fullscreen();
		
		
		
		
		
		
		
		}

}
