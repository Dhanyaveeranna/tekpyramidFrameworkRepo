package auto_suggestion;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class approach_1 {
public static void main(String[] args) {
	
	
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.flipkart.com/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	WebElement srf = driver.findElement(By.xpath("//input[contains(@class,'lNPl8b')]"));
	srf.sendKeys("nike");
	WebElement stf = driver.findElement(By.xpath("(//div[contains(@class,'URRkKz')])[2]"));
	stf.click();
	
}
}
