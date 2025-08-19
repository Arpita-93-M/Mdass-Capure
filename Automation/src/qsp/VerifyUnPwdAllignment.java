package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyUnPwdAllignment {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
	    driver.get("https://www.facebook.com/");
	    int password = driver.findElement(By.id("passContainer")).getLocation().getX();
	    int login = driver.findElement(By.id("email")).getLocation().getX();
	    System.out.println(login);
	    System.out.println(password);
	    if(login==password || (login-password<=5 && login-password>=-5))
	    {
	    	System.out.println("alligned");
	    }
	    else {
	    	System.out.println("Not alligned");
	    }driver.quit();
	}

}
