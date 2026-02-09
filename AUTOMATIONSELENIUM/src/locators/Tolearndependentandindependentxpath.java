package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tolearndependentandindependentxpath {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://shoppersstack.com/");
		Thread.sleep(2000);
		//driver.findElement(By.xpath("//label[text()='Good']/..//input[@type='radio']")).click();
		driver.findElement(By.xpath("//span[text()='NIYA ']/..//span[text()='₹'])[1]")).click();
				
	}
	
		
	}


