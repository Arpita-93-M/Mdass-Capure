package qsp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AlphabeticOrder {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
	    driver.get("file:///C:/Users/arpitham2014/Desktop/Hotel.html");
	    Thread.sleep(1000);
	    WebElement allOption = driver.findElement(By.id("mtr"));
	    Select sel=new Select(allOption);
	    List<WebElement> alloptions = sel.getOptions();
	    List<String> al=new ArrayList<String>();
	    for(WebElement option:alloptions)
	    {
	    	al.add(option.getText());
	    		
	    }
	    Collections.sort(al);
	    for(String alloption:al)
	    {
	    	System.out.println(alloption);
	    }driver.quit();
	}

}
