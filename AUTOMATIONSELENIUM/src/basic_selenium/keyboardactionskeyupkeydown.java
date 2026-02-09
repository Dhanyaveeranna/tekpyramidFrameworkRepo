package basic_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class keyboardactionskeyupkeydown {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		//create action class
				Actions action=new Actions(driver);
				
				WebElement stf = driver.findElement(By.xpath("//input[contains(@class,'lNPl8b')]"));
				Thread.sleep(2000);
				action.moveToElement(stf).click().keyDown(Keys.SHIFT).sendKeys("mobiles").keyUp(Keys.SHIFT).perform();
	}

}
