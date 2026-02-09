package javascriptecexutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class executewitharguments {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement sbt = driver.findElement(By.xpath("//input[contains(@type,'submit')]"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		//if its giving collections of html go for arguments
		js.executeScript("arguments[0].click()", sbt);
		
	}

}
