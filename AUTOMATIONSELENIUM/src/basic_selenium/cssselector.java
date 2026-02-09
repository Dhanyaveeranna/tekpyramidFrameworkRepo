package basic_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssselector {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/register");
		driver.manage().window().maximize();
		//driver.findElement(By.cssSelector("input[id='small-searchterms']")).sendKeys("computer");1)
		//driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("computer");2)#->id
		driver.findElement(By.cssSelector(".search-box-text.ui-autocomplete-input")).sendKeys("computer");//3).->class & replace space with .
		driver.findElement(By.cssSelector("input[class='button-1 search-box-button']")).click();
	}

}
