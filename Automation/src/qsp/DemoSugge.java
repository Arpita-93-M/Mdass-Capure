package qsp;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoSugge {

	public static void main(String[] args) throws InterruptedException, IOException {
    FileInputStream fis=new FileInputStream("./data/login.property");
    Properties p=new Properties();
    p.load(fis);
    String url = p.getProperty("url");
    String un = p.getProperty("un");
    String pwd = p.getProperty("pwd");
    WebDriver driver=new ChromeDriver();
    driver.get(url);
    driver.switchTo().activeElement().sendKeys(un);
    driver.findElement(By.name("pwd")).sendKeys(pwd+Keys.ENTER);
    driver.navigate().back();
    driver.close();
    
    
   

	}

}
