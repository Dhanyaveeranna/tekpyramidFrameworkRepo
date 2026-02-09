package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class moveto_element {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.myntra.com/");
		
		
		Actions action =new Actions(driver);
		WebElement profile = driver.findElement(By.xpath("//span[contains(@data-reactid,'988')]"));
		
		action.moveToElement(profile).build().perform();
	}

}
