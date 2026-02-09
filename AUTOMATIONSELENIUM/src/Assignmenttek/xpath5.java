package Assignmenttek;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath5 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_6j7dxt8smw_e&adgrpid=155259814793&hvpone=&hvptwo=&hvadid=674842289464&hvpos=&hvnetw=g&hvrand=5066653279512360040&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9062010&hvtargid=kwd-12692811&hydadcr=5624_2359483&gad_source=1");
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//button[contains(text(),'Continue shopping')]")).click();
		driver.findElement(By.xpath("//input[contains(@id,'twotabsearchtextbox')]")).sendKeys("hot wheels subaru");
		
		driver.findElement(By.xpath("//input[contains(@type,'submit')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[contains(text(),'Subaru BRZ J-Imports Ages 3 Years and Up 48/250 (White)')]")).click();
		driver.findElement(By.xpath("//input[contains(@name,'29')]")).click();
		
		//driver.findElement(By.xpath("//input[contains(@name,'29')]")).click();
	}

}
