package basic_selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class synchronization_implicitwait {
	
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement stf = driver.findElement(By.xpath("//input[contains(@id,'small-searchterms')]"));
		stf.sendKeys("mobiles");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		WebElement sbtn = driver.findElement(By.xpath("//input[contains(@type,'submit')]"));
		sbtn.click();
		
	}

}
