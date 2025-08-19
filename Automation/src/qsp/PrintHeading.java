package qsp;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintHeading {

	public static void main(String[] args) throws InterruptedException {
      WebDriver driver=new ChromeDriver();
      driver.get("https://indianexpress.com/");
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
      
      driver.manage().window().maximize();
      Thread.sleep(1000);
      List<WebElement> hdng = driver.findElements(By.xpath("//div[@class='title']"));
      
     int count = hdng.size();
      System.out.println(count);
      for(WebElement hdngs:hdng)
      {
    	 Thread.sleep(1000);
    	  System.out.println(hdngs.getText());
      }
      driver.close();
	}

}
