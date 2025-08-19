package qsp;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class allSugg {

	public static void main(String[] args) throws InterruptedException {
    WebDriver driver=new ChromeDriver();
    driver.get("https://selenium.org/");
	String url = driver.getCurrentUrl();
	if(url.equals("https://selenium.div/")) {
		System.out.println("pass");
	}
	else {
		System.out.println("fail");
		
	}
    
	}

}
