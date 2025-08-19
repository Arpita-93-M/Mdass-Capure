package qsp;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintAllTittle {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
	    driver.get("https://secure.indeed.com/auth?hl=en&continue=%2Fsettings%2Faccount");
	    List<WebElement> whs = driver.findElements(By.xpath("//span[contains(text(),'Continue with')]"));
	    for(WebElement wh:whs)
	    {
	    	wh.click();	
	    	
	    }
	    Set<String> allWindow = driver.getWindowHandles();
	    for(String wh:allWindow)
	    {
	    	driver.switchTo().window(wh);
			String title = driver.getTitle();
	    	System.out.println(title);
	    	
	    }
	}

}
