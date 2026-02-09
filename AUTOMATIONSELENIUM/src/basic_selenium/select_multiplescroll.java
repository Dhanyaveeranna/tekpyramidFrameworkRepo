package basic_selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class select_multiplescroll {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1&scenario=1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   
		WebElement multiple1 = driver.findElement(By.id("select-multiple-native"));
		Select objsel=new Select(multiple1);
		System.out.println(objsel.isMultiple());
		Thread.sleep(2000);
		objsel.selectByVisibleText("Mens Cotton Jacket...");
		objsel.selectByVisibleText("Mens Casual Slim Fit...");
		
		
		
		objsel.deselectByVisibleText("Mens Casual Slim Fit...");
		
		
	}

}
