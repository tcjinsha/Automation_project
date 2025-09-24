package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Finddoctorpage {
	WebDriver driver; //null
	   
	By doctor =By.xpath("//*[@id=\"__next\"]/header/nav[2]/div/div/div[4]");	
	public Finddoctorpage(WebDriver driver)
	{
		this.driver=driver;
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	public void search()
	{
		driver.findElement(doctor).click();
	}
}
