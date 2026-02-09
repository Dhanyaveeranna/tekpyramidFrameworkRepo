package basic_selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class findelements {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		//iterate using for loop
		
//		List<WebElement> list = driver.findElements(By.xpath("//input[contains(@type,'radio')]"));
//		for(int i=0;i<=list.size()-1;i++)
//		{
//			String text = list.get(i).getText();
//			System.out.println(text);
//		}
		
		
		//iterate using for each loop->didnt work
		List<WebElement> list = driver.findElements(By.xpath("//a"));
		for(WebElement element:list )
		{
			String url = element.getAttribute("href");
			System.out.println(url);
			
		}
		
//		//radiobutton
//		List<WebElement> list = driver.findElements(By.xpath("//input[contains(@type,'radio')]"));
//		for(WebElement element:list)
//		{
//			element.click();
//			System.out.println(element.isSelected());
//		}
		
		
	}

}
