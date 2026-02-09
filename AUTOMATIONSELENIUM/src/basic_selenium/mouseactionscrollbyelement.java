package basic_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mouseactionscrollbyelement {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		Actions action=new Actions(driver);
		WebElement myacc = driver.findElement(By.xpath("//a[contains(text(),'Brand Directory')]"));
		action.scrollToElement(myacc).build().perform();
	}

}
