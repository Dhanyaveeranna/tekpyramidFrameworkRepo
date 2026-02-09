package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class keyboard_keyup_n_down {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		Actions action=new Actions(driver);
		WebElement stf = driver.findElement(By.xpath("//input[contains(@id,'name')]"));
		action.moveToElement(stf).click().keyDown(Keys.SHIFT).sendKeys("dhanya").keyUp(Keys.SHIFT).build().perform();
		
	}

}
