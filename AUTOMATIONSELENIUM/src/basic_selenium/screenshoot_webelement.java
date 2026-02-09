package basic_selenium;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class screenshoot_webelement {
	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		WebElement stf = driver.findElement(By.xpath("//input[contains(@id,'small-searchterms')]"));
		stf.sendKeys("mobiles");
		
		//typecasting
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		File srf = stf.getScreenshotAs(OutputType.FILE);
		File dtf = new File("./screenshot/searchtextfield.png");
		FileHandler.copy(srf, dtf);
		
		
		
	}

}
