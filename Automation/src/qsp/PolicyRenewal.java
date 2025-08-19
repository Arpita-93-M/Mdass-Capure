package qsp;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PolicyRenewal {

	public static void main(String[] args) {
    WebDriver driver=new ChromeDriver();
    driver.get("https://www.careinsurance.com/rhicl/proposalcp/renew/index-care");
    driver.findElement(By.id("policynumber")).sendKeys("123");
    driver.findElement(By.id("dob")).click();
    
    
	}

};