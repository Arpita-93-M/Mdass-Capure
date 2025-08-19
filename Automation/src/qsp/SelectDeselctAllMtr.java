package qsp;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDeselctAllMtr {

	public static void main(String[] args) {
    WebDriver driver=new ChromeDriver();
    driver.get("file:///C:/Users/arpitham2014/Desktop/Hotel.html");
    WebElement mtrListbox = driver.findElement(By.id("mtr"));
    Select s=new Select(mtrListbox);
    List<WebElement> allOptions = s.getOptions();
    int count = allOptions.size();
    System.out.println(count);
    for(int i=0;i<count;i++)
    {
    	s.selectByIndex(i);
    	
    }
    List<WebElement> option = s.getAllSelectedOptions();
    	
		for(WebElement options:option)
		{
    		String text = options.getText();
    	System.out.println(text);
    }
    	s.deselectAll();	
	}


}
