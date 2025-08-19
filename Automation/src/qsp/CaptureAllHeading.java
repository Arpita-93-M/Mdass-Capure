package qsp;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureAllHeading {

	public static void main(String[] args) {
     WebDriver driver=new ChromeDriver();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
     driver.manage().window().maximize();
     driver.get("http://localhost:8080/login.do");
     driver.switchTo().activeElement().sendKeys("admin");
     driver.findElement(By.name("pwd")).sendKeys("manager");
     driver.findElement(By.xpath("//div[text()='Login ']")).click();
     driver.findElement(By.xpath("//div[contains(text(),'Help')]")).click();
     driver.findElement(By.linkText("About your actiTIME")).click();
     driver.findElement(By.linkText("About your actiTIME")).click();
     
     
     
     
	}

}
