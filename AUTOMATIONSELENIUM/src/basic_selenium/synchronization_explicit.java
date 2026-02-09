                                                                                                                            ccc package basic_selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class synchronization_explicit {
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement stf = driver.findElement(By.xpath("//input[contains(@id,'small-searchterms')]"));
		//is hardcoded wait
		//is mandatory wait
		//irespective of the result displayed on page or nt it will wait 
		//Thread.sleep(2000);
		
		
		
		//explict wait
		//0->lowerlimit
		//15->upperlimit
		//doesnt wait unessarily
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(stf));
		driver.quit();
		
		
		
		
		
	}

}
