package basic_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mouseactions {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/books");
		
		
		//create action class
		Actions action=new Actions(driver);
		WebElement computers = driver.findElement(By.xpath("//a[contains(text(),'Computers')]"));
		action.moveToElement(computers).build().perform();
		Thread.sleep(2000);
		WebElement desk = driver.findElement(By.xpath("(//a[contains(text(),'Desktops')])[1]"));
		action.moveToElement(desk).click().build().perform();
		
		
		
	}

}
