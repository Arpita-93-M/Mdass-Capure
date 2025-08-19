package qsp;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragDop {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
	    driver.get("https://demoapps.qspiders.com/ui/dragDrop/dragToMultiple?sublist=3");
	    WebElement mobile1 = driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
	    WebElement mobileAcc = driver.findElement(By.id("dropZone1"));
	    Actions a=new Actions(driver);
	    a.dragAndDrop(mobile1, mobileAcc).perform();
	    }

}
