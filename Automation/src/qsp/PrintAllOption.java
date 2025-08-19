package qsp;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PrintAllOption {

	public static void main(String[] args) throws InterruptedException {
		  WebDriver driver=new ChromeDriver();
		    driver.get("file:///C:/Users/arpitham2014/Desktop/Hotel.html");
		    Thread.sleep(1000);
		    WebElement allOptions = driver.findElement(By.id("mtr"));
		    Select sel=new Select(allOptions);
		    List<WebElement> allO = sel.getOptions();
		    System.out.println(allO.size());
		    Set<String> opions=new TreeSet<String>();
		    for(WebElement option:sel.getOptions())
		    {
		    	String text = option.getText();
		    	opions.add(text);
		    
		    }
		    
		    for(String alloption:opions)
		    {
		    	
		    	System.out.println(alloption);
		    }
		    
      driver.quit();
	}
}
