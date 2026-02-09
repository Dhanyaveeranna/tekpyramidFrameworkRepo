package basic_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demoworkshop 
{
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/");
	driver.manage().window().maximize();
	driver.findElement(By.linkText("Register")).click();
	Thread.sleep(1000);
	driver.findElement(By.id("gender-male")).click();
	driver.findElement(By.id("FirstName")).sendKeys("dhanya");
	driver.findElement(By.id("LastName")).sendKeys("v");
	driver.findElement(By.id("Email")).sendKeys("abc@gmail.com");
	driver.findElement(By.id("Password")).sendKeys("secret");
	driver.findElement(By.id("ConfirmPassword")).sendKeys("secret");
	driver.findElement(By.id("register-button")).click();
	
	
}
}
