package qsp;

import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintAllNames {

	public static void main(String[] args) {
     WebDriver driver=new ChromeDriver();
     driver.get("https://www.flipkart.com/");
     driver.findElement(By.name("q")).sendKeys("iphone 16 promax"+Keys.ENTER);
     List<WebElement> phones = driver.findElements(By.xpath("//div[contains(text(),'Apple iPhone 16 Pro Max')]"));
     List<WebElement> pPrice = driver.findElements(By.xpath("//div[contains(text(),'Apple iPhone 16 Pro Max')]/../../div/div[1]/div[1]/div[1]"));
     int count = phones.size();
     List<String> al1=new ArrayList<String>();
     List<String> al2=new ArrayList<String>();
      for(WebElement phone:phones)
     {
    	 al1.add(phone.getText());
     }
      for(WebElement price:pPrice)
      {
    	  al2.add(price.getText());
      }
      
      for(int i=0; i<count; i++)
      {
      
      System.out.println(al1.get(i)+"---->\t"+al2.get(i));
      }
     driver.close();
	}

}
