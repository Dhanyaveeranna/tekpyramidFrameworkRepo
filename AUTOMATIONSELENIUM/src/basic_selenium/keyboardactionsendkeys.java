package basic_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class keyboardactionsendkeys {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		//create action class
		Actions action=new Actions(driver);
		
		WebElement stf = driver.findElement(By.xpath("//input[contains(@class,'lNPl8b')]"));
		action.moveToElement(stf).click().sendKeys("mobiles").build().perform();
		
	}

}
