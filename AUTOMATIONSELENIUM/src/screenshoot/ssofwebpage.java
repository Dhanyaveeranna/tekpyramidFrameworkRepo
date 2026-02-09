package screenshoot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ssofwebpage {
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		//typecasting takescreenshoot
		TakesScreenshot ts= (TakesScreenshot) driver;
		File srf = ts.getScreenshotAs(OutputType.FILE);
		File dstf = new File("./screenshoot1/home.png");
		FileHandler.copy(srf, dstf);
		
			
			
	}

}
