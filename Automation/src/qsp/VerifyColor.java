package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyColor {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
	    driver.get("https://www.facebook.com/");
	    WebElement ClrFnt = driver.findElement(By.linkText("Forgotten password?"));
	    String color = ClrFnt.getCssValue("color");
	    String fontSize = ClrFnt.getCssValue("font-size");
	    String fontStyle = ClrFnt.getCssValue("font-family");
	    
	    System.out.println("Colour: "+color+"font-size: "+fontSize+"font-family: "+fontStyle);
	    driver.quit();
	}

}
