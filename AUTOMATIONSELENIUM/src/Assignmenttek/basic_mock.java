package Assignmenttek;

import java.sql.Date;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class basic_mock {
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.findElement(By.id("name")).sendKeys("dhanya");
		driver.findElement(By.id("email")).sendKeys("abw@gmail.com");
		driver.findElement(By.id("phone")).sendKeys("93874893248");
		driver.findElement(By.id("textarea")).sendKeys("above the earth");
		driver.findElement(By.id("female")).click();
		driver.findElement(By.id("sunday")).click();
		driver.findElement(By.xpath("//option[contains(text(),' United States')]")).click();
		driver.findElement(By.xpath("(//option[contains(text(),'Red')])[1]")).click();
		driver.findElement(By.xpath("//option[contains(text(),' Cheetah')]")).click();
		
		driver.findElement(By.id("datepicker")).click();
		driver.findElement(By.xpath("//span[contains(text(),'January')]")).click();
		driver.findElement(By.xpath("(//a[contains(@class,'ui-state-default')])[2]")).click();
		driver.findElement(By.xpath("//span[contains(@class,'ui-datepicker-year')]")).click();
	
	driver.findElement(By.id("txtDate")).click();
		driver.findElement(By.xpath("//option[contains(text(),'Jan')]")).click();
		driver.findElement(By.xpath("//option[contains(text(),'2025')]")).click();
		driver.findElement(By.xpath("(//a[contains(@class,'ui-state-default')])[1]")).click();
		driver.findElement(By.xpath("//input[@id='start-date']")).click();
		
		
		
		
//		driver.quit();
//		
		
		
		
	

		
//		WebElement start = driver.findElement(By.xpath("//input[contains(@id,'start-date')]"));
//		start.sendKeys("12-11-2023");
//		
//		WebElement end = driver.findElement(By.xpath("//input[contains(@id,'end-date')]"));
//		end.sendKeys("1-12-2025");
		
//		
//		
	driver.findElement(By.xpath("//button[contains(@class,'submit-btn')]")).click();
	
	
	
	Thread.sleep(2000);
	Actions action=new Actions(driver);
	WebElement src = driver.findElement(By.xpath("//div[contains(@id,'draggable')]"));
	WebElement dest = driver.findElement(By.xpath("//div[contains(@id,'droppable')]"));
	action.dragAndDrop(src, dest).build().perform();
//		
//		
//		
//		
//		
//		
//		
//		driver.findElement(By.xpath("//h2[contains(text(),'Drag and Drop')]"));
//	Actions action1=new Actions(driver);
//	WebElement main = driver.findElement(By.xpath("//h2[contains(text(),'Drag and Drop')]"));
//		action1.moveToElement(main).perform();
//		WebElement src = driver.findElement(By.id("draggable"));
//		WebElement dst = driver.findElement(By.id("droppable"));
//		action1.dragAndDrop(src, dst);
//		
		
	}

}
