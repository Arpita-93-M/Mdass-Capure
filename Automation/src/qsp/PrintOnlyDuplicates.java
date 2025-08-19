package qsp;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PrintOnlyDuplicates {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
	    driver.get("file:///C:/Users/arpitham2014/Desktop/Hotel.html");
	    Thread.sleep(1000);
	    WebElement mtrListbox = driver.findElement(By.id("mtr"));
	    Select sel=new Select(mtrListbox);
	    List<WebElement> alloptions = sel.getOptions();
	    
	   Set<String> hs=new HashSet<String>();
	   for(WebElement option:alloptions)
	   {
		   String text = option.getText();
		  if(!hs.add(text))
				  {
			  System.out.println(option.getText());
			  
				  }
	   }
	     
	    	driver.quit();
	    }

}
