package basic_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class shadowrootclose {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demoapps.qspiders.com/ui/shadow/closed?sublist=1");
		Thread.sleep(2000);
		
		
		//login attached text
		driver.findElement(By.xpath("//h1[contains(text(),'Login')]")).click();
		Thread.sleep(2000);
		
		
		//create action class
		Actions action=new Actions(driver);
		//create tab for username
		action.sendKeys(Keys.TAB).build().perform();
		action.sendKeys("dhanya").build().perform();
		Thread.sleep(2000);
		
		//create tab for password
		action.sendKeys(Keys.TAB).build().perform();
		action.sendKeys("abc").build().perform();
	}

}
