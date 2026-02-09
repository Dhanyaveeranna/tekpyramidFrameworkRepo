package webelementsmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tolearnscrollheight {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.abhibus.com/?utm_source=google&utm_medium=cpc&utm_campaign=Abhibus_Brand&utm_term=abhibus&utm_content=Brand&gad_source=1&gad_campaignid=14578306550&gbraid=0AAAAABNk5Gs72LWZ0H4vqh9RIfDqtFLYJ&gclid=CjwKCAjw0sfHBhB6EiwAQtv5qUkYaOL1IjLL43XKxHCnTzLIBjkU3CeykYY1ZZ1y9RrpIO9BAhV1MxoCVyoQAvD_BwE");
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		Thread.sleep(2000);
		js.executeScript("history.go()");
		WebElement login = driver.findElement(By.xpath("//span[text()='Login/SignUp']"));
		js.executeScript("arguments[0].click()", login);
		
		WebElement tel = driver.findElement(By.xpath("//input[@inputmode='tel']"));
		js.executeScript("arguments[0].value='9740205653'", tel);
	}

}
