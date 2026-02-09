package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class scroll_by_amount {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		Actions action=new Actions(driver);
		WebElement src = driver.findElement(By.xpath("//h2[contains(text(),'Visitors')]"));
		action.scrollByAmount(30, 50).build().perform();
	}

}
