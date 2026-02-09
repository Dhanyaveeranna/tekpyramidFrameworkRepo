package Assignmenttek;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_6j7dxt8smw_e&adgrpid=155259814793&hvpone=&hvptwo=&hvadid=674842289464&hvpos=&hvnetw=g&hvrand=3708676821370364500&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9062072&hvtargid=kwd-12692811&hydadcr=5624_2359483&gad_source=1");
driver.findElement(By.xpath("//button[contains(text(),'Continue shopping')]")).click();
driver.manage().window().maximize();
Thread.sleep(2000);
		driver.findElement(By.xpath("//input[contains(@id,'twotabsearchtextbox')]")).sendKeys("samsung");
		driver.findElement(By.xpath("//input[contains(@id,'nav-search-submit-button')]")).click();
		
		String text = driver.findElement(By.xpath("(//span[contains(@class,'a-price-whole')])[1]")).getText();
		System.out.println(text);
	
	
}
	
	
	}