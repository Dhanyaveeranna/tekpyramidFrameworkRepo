package synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class fluentwait {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement link = driver.findElement(By.xpath("//a[contains(@class,'ico-register')]"));
		link.click();
		//create new object for fluent wait
		FluentWait wait=new FluentWait(driver);
		wait.pollingEvery(Duration.ofSeconds(0));//->lowerlimit
		wait.withTimeout(Duration.ofSeconds(15));//->upperlimit
		wait.until(ExpectedConditions.elementToBeClickable(link));
		
		
		
	}

}
