package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment7 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.redbus.in/");
		
		driver.findElement(By.xpath("//span[text()='Train tickets']")).click();
		Thread.sleep(3000);
		//driver.findElement(By.xpath("//button[text()='Continue']")).click();
		
		driver.findElement(By.xpath("//span[text()='Live train status']")).click();
		//Thread.sleep(2000);
		driver.findElement(By.xpath("//img[@alt='user profile']")).click();
		driver.findElement(By.xpath("//div[text()='SignUp / Signin']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@class='num_input']")).sendKeys("36164764");
	
		
	}

}
