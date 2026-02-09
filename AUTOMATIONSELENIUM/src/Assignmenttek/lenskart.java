package Assignmenttek;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class lenskart {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.lenskart.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		Actions action=new Actions(driver);
		WebElement location = driver.findElement(By.xpath("(//a[contains(@class,'sc-7151b5f7-1 hMYXvh getGaData')])[1]"));
		action.moveToElement(location).build().perform();
		
//		WebElement stf = driver.findElement(By.xpath("//input[contains(@placeholder,'Search by State/Pincode/Locality')]"));
//		action.moveToElement(stf).sendKeys("banglore").build().perform();
		
		
	
	}

}
