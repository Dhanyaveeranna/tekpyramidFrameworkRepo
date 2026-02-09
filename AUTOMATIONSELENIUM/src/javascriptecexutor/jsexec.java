package javascriptecexutor;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class jsexec {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		
		//typecasting javascriptexecutor
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("document.getElementById('small-searchterms').value='mobiles';");
	}

}
