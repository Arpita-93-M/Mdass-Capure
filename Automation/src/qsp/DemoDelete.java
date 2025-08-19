package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoDelete {

	public static void main(String[] args) throws InterruptedException {
     WebDriver driver=new ChromeDriver();
     Thread.sleep(2000);
     driver.get("https://demoapps.qspiders.com/ui/dragDrop/dragToCorrect?sublist=2");
     Thread.sleep(2000);
     driver.findElement(By.className("draggable"));
     

	}

}
