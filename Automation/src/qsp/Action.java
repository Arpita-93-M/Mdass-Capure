package qsp;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Action {

	public static void main(String[] args) {
    WebDriver driver=new ChromeDriver();
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
    driver.get("https://www.vtiger.com/");
    WebElement lgn = driver.findElement(By.xpath("//span[text()=' Login']"));
    Actions a=new Actions(driver);
    a.doubleClick(lgn).perform();
    
    String title = driver.getTitle();
	System.out.println(title);
	String aTitle = "Login - Vtiger";
	if(title.equals(aTitle))
	
       System.out.println("Login page displayed and pass");
	
	else
	
	   System.out.println("Login page not displayed and fail");
	driver.quit();
	}

}
