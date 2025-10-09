package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Finddoctorpage {
	WebDriver driver; //null
	   
	By finddoctor =By.xpath("//*[@id=\"__next\"]/header/nav[2]/div/div/div[4]");	
	By searchdoc =By.xpath("//*[@id=\"__next\"]/main/div/section/div/div[2]/div[1]/div/div[1]/input");
	By arundoctor=By.linkText("Dr. Arun Bal");
	By book=By.xpath("//*[@id=\"__next\"]/main/div/section[1]/div/div/div[2]/div/div[4]/a");
	public Finddoctorpage(WebDriver driver)
	{
		this.driver=driver;
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	public void search(String docName)
	{
		driver.findElement(finddoctor).click();
		driver.findElement(searchdoc).sendKeys(docName);
		driver.findElement(arundoctor).click();
        driver.findElement(book).click();
	}
}
