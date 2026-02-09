package webelement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TolearngetCssvalue {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/login");
		
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		WebElement element = driver.findElement(By.xpath("//div[@class='validation-summary-errors']"));
		 String color = element.getCssValue("color");
		String fontsize = element.getCssValue("font-size");
		 String fontfamily = element.getCssValue("font-family");
		 System.out.println(color);
		 System.out.println(fontsize);
		 System.out.println(fontfamily);
		
	}

}
