package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class clickandhold {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		Actions action=new Actions(driver);
		
		WebElement src = driver.findElement(By.xpath("//div[contains(@id,'draggable')]"));
		WebElement dest = driver.findElement(By.xpath("//div[contains(@id,'droppable')]"));
		action.clickAndHold(src).moveToElement(dest).build().perform();
	}

}
