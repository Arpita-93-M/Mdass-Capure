package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		Thread.sleep(1000);
	    driver.get("https://demoapps.qspiders.com/");
	    driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//section[text()='Frames']")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//section[text()='iframes']")).click();
	    Thread.sleep(1000);
	    driver.findElement(By.xpath("//a[text()='Nested iframe']")).click();
	    Thread.sleep(1000);
	    driver.switchTo().frame(0);
	    Thread.sleep(1000);
	    String email = driver.findElement(By.xpath("//p[text()='Admin@gmail.com']")).getText();
	    Thread.sleep(1000);
	    driver.switchTo().frame(0);
	    driver.findElement(By.id("email")).sendKeys(email);
	    driver.switchTo().parentFrame();
	    String pwd = driver.findElement(By.xpath("(//p[text()='Admin@1234'])[1]")).getText();
	    driver.switchTo().frame(0);
	    driver.findElement(By.id("password")).sendKeys(pwd);
	    driver.switchTo().parentFrame();
	    String cmfpwd = driver.findElement(By.xpath("(//p[text()='Admin@1234'])[2]")).getText();
	    Thread.sleep(1000);
	    driver.switchTo().frame(0);
	    driver.findElement(By.id("confirm-password")).sendKeys(cmfpwd);
	    Thread.sleep(1000);
	    driver.findElement(By.id("submitButton")).click();
	    Thread.sleep(1000);
	    driver.switchTo().defaultContent();
	    boolean status = driver.findElement(By.xpath("//div[text()='Sign up successful!']")).isDisplayed();
	    if(status==true)
	    {
	    	System.out.println("Displayed");
	    }
	    else
	    {
	    	System.out.println("Not Displayed");
	    }
	    driver.quit();
	        
	}

}
