package qsp;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintAllContent {

	public static void main(String[] args) {
     WebDriver driver=new ChromeDriver();
     driver.get("http://localhost:8080/login.do");
     List<WebElement> content = driver.findElements(By.tagName("body")); 
     for(WebElement contents:content)
     {
    	String text = contents.getText();
    	System.out.println(text);
     }
     
	}

}
