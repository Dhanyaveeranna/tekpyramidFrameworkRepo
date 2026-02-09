package basic_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mouseactionclickandhold {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(2000);
		//create action class
				Actions action=new Actions(driver);
				
				//create source class
				WebElement source = driver.findElement(By.xpath("//div[contains(@id,'draggable')]"));
				Thread.sleep(2000);
				
				//create target class
				WebElement target = driver.findElement(By.xpath("//div[contains(@id,'droppable')]"));
				
				action.clickAndHold(source).moveToElement(target).click().build().perform();
	}

}
