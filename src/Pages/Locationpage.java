package Pages;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class Locationpage {
	WebDriver driver; //null
   
	By contactus =By.xpath("/html[1]/body[1]/div[1]/header[1]/nav[2]/div[1]/div[1]/div[7]/a[1]/span[1]");
	By dir=By.xpath("//*[@id=\"__next\"]/main/div/section[2]/div/div[2]/div/div/div/div[1]/div/div/div/div[2]/div[2]/a");
	By getloc=By.xpath("//*[@id=\"QA0Szd\"]/div/div/div[1]/div[2]/div/div[1]/div/div/div[4]/div[1]/button/span/span");
	By start=By.xpath("//*[@id=\"sb_ifc50\"]/input");
	public Locationpage(WebDriver driver)
	{
		this.driver=driver;
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	//---method creations--------
	public void findloc(String startloc) throws Exception
	{
		driver.findElement(contactus).click();
		JavascriptExecutor js=(JavascriptExecutor)driver;	
	    js.executeScript("arguments[0].scrollIntoView();",driver.findElement(dir));
		String parentwindow=driver.getWindowHandle();
		Thread.sleep(500);
		driver.findElement(dir).click();
		Set<String> childwindow = driver.getWindowHandles(); 
		 for(String s:childwindow)
		 {
			 if(!s.equalsIgnoreCase(parentwindow)) 
			 {
				 driver.switchTo().window(s);
				 driver.findElement(getloc).click();
				 driver.findElement(start).sendKeys(startloc,Keys.ENTER);
				 Thread.sleep(8000);
				 driver.close();
			 }
			 }
	}
}
