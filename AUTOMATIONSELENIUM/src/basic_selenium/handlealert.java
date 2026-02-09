package basic_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class handlealert {
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//input[contains(@type,'submit')]")).submit();
		Thread.sleep(2000);
		//2ways->+ve ->simple->accept & -ve->confirmation->dismiss
		driver.switchTo().alert().accept();
		
		
	}

}
