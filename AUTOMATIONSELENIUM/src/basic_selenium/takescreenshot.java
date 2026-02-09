package basic_selenium;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
//import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;


public class takescreenshot {
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		
		//Typecast to get the capabilities of takescreenshoot interface to the driver instance
		//typecasting
		//Takescreenshoot->interface
		TakesScreenshot ts=(TakesScreenshot)driver;
		
		//acts as ah source file
		File srcf = ts.getScreenshotAs(OutputType.FILE);
		
		//acts as ah destination file
		File desf = new File("./screenshot/homepage.png");
		
		//use filehandler->to copy the srcf to destf
		FileHandler.copy(srcf, desf);
	     
		
		
		
		
		
		

		
	}

}
