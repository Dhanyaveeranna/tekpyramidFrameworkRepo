package select_class;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class select_by {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		WebElement book = driver.findElement(By.xpath("(//a[contains(text(),'Books')])[1]"));
		book.click();
		
		//selectby_index
		WebElement sort = driver.findElement(By.id("products-viewmode"));
		
		Select objsel= new Select(sort);
		objsel.selectByIndex(4);
		
	}

}
