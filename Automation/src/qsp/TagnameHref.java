package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagnameHref {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
	    driver.get("https://www.facebook.com/");
	    String tagName = driver.findElement(By.linkText("Forgotten password?")).getTagName();
	    String href = driver.findElement(By.linkText("Forgotten password?")).getAttribute("href");
	    System.out.println("Tagname of forgot Passwod is: "+tagName);
	    System.out.println("href of forgot Passwod is:"+href);
	    
	    
	}

}
