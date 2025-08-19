package qsp;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VrifyGenderRadioButton {

	public static void main(String[] args) {
    WebDriver driver=new ChromeDriver();
    driver.get("https://www.facebook.com/r.php?entry_point=login");
    List<WebElement> rButton = driver.findElements(By.id("sex"));
    List<Integer> yaxisRButton = new ArrayList<>();
    for(WebElement button:rButton)
    {
    	yaxisRButton.add(button.getLocation().getX());
    	System.out.println(yaxisRButton.getLast());
   }
    boolean status=true;
    for(int j=1;j<yaxisRButton.size();j++)
    	{
    		if((int)yaxisRButton.get(0) != (int)yaxisRButton.get(j))
    		{
    			System.out.println(yaxisRButton.get(0)+" "+yaxisRButton.get(j));
    			status=false;
    			break;
    		}
    	}

    if(status==true)
        System.out.println("pass");
    else
    	System.out.println("Fail");
	driver.quit();
	}
}
