package qsp;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoQspiderAutoSggn {

	public static void main(String[] args) throws InterruptedException {
    WebDriver driver=new ChromeDriver();
    driver.get("https://www.google.com/");
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    driver.findElement(By.id("APjFqb")).sendKeys("qspider");
    List<WebElement> allSggns = driver.findElements(By.xpath("//ul/li[@role='presentation']"));
    for(int i=0;i<allSggns.size();i++)
    {
    	String text = allSggns.get(i).getText();
        System.out.println(text);
        
    }
    for(int i=0;i<allSggns.size();i++)
    {
    Thread.sleep(2000);
    allSggns.get(2).click();
    }
    driver.quit();
	}

}
