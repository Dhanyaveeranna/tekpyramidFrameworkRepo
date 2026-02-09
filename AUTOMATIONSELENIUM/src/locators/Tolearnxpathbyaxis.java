package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tolearnxpathbyaxis {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("file:///C:/Users/HP/OneDrive/Desktop/movi.html");
		String text = driver.findElement(By.xpath("//td[text()='KANTARA']/following-sibling::td[2]")).getText();
		String collection = driver.findElement(By.xpath("//td[text()='SALAR']/preceding-sibling::td")).getText();
		System.out.println(text);
		System.out.println(collection);
	}

}
