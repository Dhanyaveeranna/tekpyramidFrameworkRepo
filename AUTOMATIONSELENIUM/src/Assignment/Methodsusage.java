package Assignment;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Methodsusage {
	public static  WebDriver Launch()

	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		return driver;
	}
	public static void openUrl(WebDriver driver,String url)
	{
		driver.get("https://shoppersstack.com/products_page/46");
		
	}
	public static void closeBrowser(WebDriver driver) 
	{
        driver.quit();
	}
	public static Dimension get
	{
		
	}

}
