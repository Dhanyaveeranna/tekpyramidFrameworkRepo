package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignmant6 {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.partialLinkText("Log")).click();
		
		driver.findElement(By.className("email")).sendKeys("dhanya@gmail.com");
		driver.findElement(By.className("password")).sendKeys("dhan123");
		
		driver.findElement(By.cssSelector("input[value='Log in']")).click();
		
	}

}
