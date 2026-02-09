package synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class explicitwait {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement link = driver.findElement(By.xpath("//a[contains(@class,'ico-register')]"));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		//elementtobeclickable
		wait.until(ExpectedConditions.elementToBeClickable(link));
		link.click();
		//visiblityof
		WebElement details = driver.findElement(By.xpath("//strong[contains(text(),'Your Personal Details')]"));
	wait.until(ExpectedConditions.visibilityOf(details));
	
	
	}

}
