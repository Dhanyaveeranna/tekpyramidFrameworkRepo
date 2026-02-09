package basic_selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class synchronization_fluentwait {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement stf = driver.findElement(By.xpath("//input[contains(@id,'small-searchterms')]"));
		stf.sendKeys("mobiles");
		FluentWait wait = new FluentWait(driver);
	    wait.pollingEvery(Duration.ofSeconds(1));//low limit
	    wait.withTimeout(Duration.ofSeconds(15));//upper limit
	    wait.until(ExpectedConditions.elementToBeClickable(stf));
		WebElement sbtn = driver.findElement(By.xpath("//input[contains(@type,'submit')]"));
		sbtn.click();
		
		
	    
	    
	    
	    
	    driver.quit();
	    
	    
	}

}
