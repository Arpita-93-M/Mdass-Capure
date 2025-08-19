package qsp;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginActitime {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("http://localhost:8080/login.do");
	driver.findElement(By.id("username")).sendKeys("admin");
	Thread.sleep(1000);
	driver.findElement(By.name("pwd")).sendKeys("manager");
	Thread.sleep(1000);
	driver.findElement(By.xpath("//div[contains(text(),'Login')]")).click();
	driver.close();
	
	
	

	}

}
