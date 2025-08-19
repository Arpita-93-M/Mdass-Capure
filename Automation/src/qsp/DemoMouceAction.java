package qsp;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DemoMouceAction {

	public static void main(String[] args) throws InterruptedException {
    WebDriver driver=new ChromeDriver();
    driver.get("https://demoapps.qspiders.com/");
    Thread.sleep(1000);
    driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
    Thread.sleep(2000);
    WebElement webele = driver.findElement(By.xpath("//section[text()='Web Elements']"));
    Thread.sleep(1000);
    Actions a=new Actions(driver);
    Thread.sleep(1000);
    WebElement mouceactions = driver.findElement(By.xpath("//section[text()='Mouse Actions']"));
    Thread.sleep(1000);
    a.moveToElement(webele).perform();
    Thread.sleep(1000);
    a.scrollToElement(mouceactions).perform();
    Thread.sleep(1000);
    mouceactions.click();
    Thread.sleep(1000);
    driver.findElement(By.xpath("//section[text()='Drag & Drop']")).click();
    Thread.sleep(1000);
    driver.findElement(By.linkText("Drag Position")).click();
    Thread.sleep(1000);
    List<WebElement> draggables = driver.findElements(By.className("draggable"));
    Thread.sleep(1000);
    WebElement laptop = driver.findElement(By.xpath("//div[text()='Laptop Accessories']"));
    Thread.sleep(1000);
    WebElement mobile = driver.findElement(By.xpath("//div[text()='Mobile Accessories']"));
    Thread.sleep(1000);
    for(WebElement draggable: draggables) {
    	Thread.sleep(1000);
    String text = draggable.getText();
    Thread.sleep(1000);
    if(text.contains("Mobile")) {
    	Thread.sleep(1000);
    	a.dragAndDrop(draggable, mobile).perform();
    	Thread.sleep(1000);
    }
    else if(text.contains("Laptop")) {
    	Thread.sleep(1000);
    	a.clickAndHold(draggable).moveToElement(laptop).release().perform();
    }
    }
    	
	}
}
