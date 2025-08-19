

package qsp;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindAutoSuggn {

	public static void main(String[] args) throws InterruptedException {
      WebDriver driver=new ChromeDriver();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
      driver.get("https://www.google.com/");
      driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("qspider");
      Thread.sleep(2000);
      List<WebElement> suggns = driver.findElements(By.xpath("//li[@role='presentation']"));
      Thread.sleep(2000);
      int count = suggns.size();
      System.out.println(count);
      for(int i=0;i<count;i++)
      {
    	  String text = suggns.get(i).getText();
    	  System.out.println(text);
      }
      for(int i=0;i<count;i++)
      {
    	  suggns.get(3).click();
    	 
      }
    	 
      }
      
	}



