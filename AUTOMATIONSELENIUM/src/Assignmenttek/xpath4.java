package Assignmenttek;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath4 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.myntra.com/?utm_source=dms_google&utm_medium=dms_searchbrand_cpc&utm_campaign=dms_google_searchbrand_cpc_Search_Brand_Myntra_Brand_India_BM_TROAS_SOK_New&gad_source=1&gad_campaignid=20443628324&gbraid=0AAAAADoxBh4Cp9znQF4DU1ZqNwD7pmMuS&gclid=Cj0KCQiAr5nKBhCpARIsACa_NiOcyXUbY8erMPV4nvUWHbtfzQLfxW0hrSvP1iPJ8XT8Udhw1QJq-6saAtbFEALw_wcB");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[contains(@placeholder,'Search for products, brands and more')]")).sendKeys("nike shoes");
		driver.findElement(By.xpath("//a[contains(@class,'desktop-submit')]")).click();
		driver.findElement(By.xpath("(//label[contains(@class,'common-customCheckbox vertical-filters-label')])[3]")).click();
		
	}

}
