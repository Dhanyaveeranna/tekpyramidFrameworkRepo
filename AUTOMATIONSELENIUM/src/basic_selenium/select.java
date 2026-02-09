package basic_selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class select {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.partialLinkText("Books")).click();
		Thread.sleep(2000);
		
		
		//sort drop down
		//select by visibletext
		 WebElement sort = driver.findElement(By.id("products-orderby"));
		Select objsel=new Select(sort);
		objsel.selectByVisibleText("Price: Low to High");
		Thread.sleep(2000);
		
		//display dropdown
		//selectbyvalue
		WebElement display = driver.findElement(By.id("products-pagesize"));
		Select objsel1 = new Select(display);
		//objsel1.selectByValue("https://demowebshop.tricentis.com/books?orderby=5&pagesize=8\")");
		objsel1.selectByIndex(1);
		Thread.sleep(2000);
		
		//display view as
		//select by indexing
		WebElement view = driver.findElement(By.id("products-viewmode"));
		Select objsel2 = new Select(view);
		objsel2.selectByIndex(1);
		
		//deselect options doesnot work in single select dropdwon
//		objsel2.deselectByIndex(1);
//		objsel2.selectByIndex(0);
		
		
		
		//to retrieve all the options
		WebElement sort1=driver.findElement(By.id("products-orderby"));
		Select obj4=new Select(sort1);
		
		List<WebElement> sortby_values=obj4.getOptions();
		
		for(WebElement values:sortby_values)
		{
			System.out.println(values.getText());
		}
		
		
		
		
		
		
	}

}

