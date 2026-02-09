package screenshoot;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ssofwebelement {
	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement link = driver.findElement(By.xpath("//a[contains(@class,'ico-register')]"));
		//link.click();
		TakesScreenshot ts= (TakesScreenshot)driver;
		File srf = link.getScreenshotAs(OutputType.FILE);
		File dtf = new File("./screenshoot1/register.png");
		FileHandler.copy(srf, dtf);
		
		
	}

}
