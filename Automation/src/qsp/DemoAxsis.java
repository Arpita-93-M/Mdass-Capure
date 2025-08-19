package qsp;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoAxsis {

	public static void main(String[] args) {
		 WebDriver driver=new ChromeDriver();
		    driver.get("https://www.facebook.com/r.php?entry_point=login");
		    List<WebElement> rButton = driver.findElements(By.id("sex"));
		    boolean status=true;
		    for(int i=0;i<rButton.size();)
		    {
		    	int allgn = rButton.get(i).getLocation().getY();
		    	int allgn2=rButton.get(i+1).getLocation().getY();
		    	if(allgn!=allgn2)
		    	{
		    		
		    		status=false;
		    		break;
		    	}
		    }
		  if(status==true)
		  {
			  System.out.println("pass");
		  }
		  else {
			  System.out.println("Fail");
		  }
	}

}
