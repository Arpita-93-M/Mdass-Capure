package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyAllignment {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
	    driver.get("https://www.facebook.com/");
	    WebElement login = driver.findElement(By.xpath("//input[@id='email']"));
	    WebElement pwd = driver.findElement(By.id("passContainer"));
	    int loginHt = login.getSize().getHeight();
	    int loginWdt = login.getSize().getWidth();
	    int pwdHt = pwd.getSize().getHeight();
	    int pwdWdt = pwd.getSize().getWidth();
	    if(loginHt==pwdHt && loginWdt==pwdWdt)
	    {
	    	System.out.println("pass");
	    }else {
	    	System.out.println("fail");
	    }
	    driver.quit();
	}

}
