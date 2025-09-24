package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class Appointmentpage {
//	---object repository---
WebDriver driver; //null
By booking =By.xpath("//*[@id=\"__next\"]/main/div/section[2]/div/div/nav/button[2]");

By fname=By.id("fname");
By lname=By.id("lname");
By mrd=By.id("mrd_no");
By age=By.id("age");
By gender=By.id("react-select-gender-input");
By date=By.xpath("//*[@name='day']");
By addrs=By.id("address");
By cntry=By.id("react-select-country-input");
By pincode=By.id("pin_code");
By mobile=By.name("phone_no");
By email=By.id("email");
By dep=By.id("react-select-department-input");
By ilness=By.id("describe_any_present_illness");
By submit=By.xpath("//button[@class='btn btn-primary btn-submit']");
//---constructor creation-----
public Appointmentpage(WebDriver driver)
{
	this.driver=driver;
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
}
//---method creations--------
public void appointment()
{
	driver.findElement(booking).click();
}
public void setvalues(String pname1,String pname2,String mrdno,String page,String gend,String dt,String add,String cntrry,String pin,String mobl,String mail,String dpmt,String ill ) throws Exception
{   	JavascriptExecutor js=(JavascriptExecutor)driver;
//pixel range
    js.executeScript("window.scrollBy(0,1000)", "");
	driver.findElement(fname).sendKeys(pname1);
	driver.findElement(lname).sendKeys(pname2);
	driver.findElement(mrd).sendKeys(mrdno);
	driver.findElement(age).sendKeys(page);
	driver.findElement(gender).sendKeys(gend,Keys.ENTER);
	driver.findElement(date).sendKeys(dt);
	driver.findElement(addrs).sendKeys(add);
	driver.findElement(cntry).sendKeys(cntrry,Keys.ENTER);
	driver.findElement(pincode).sendKeys(pin);
	driver.findElement(mobile).sendKeys(mobl);
	driver.findElement(email).sendKeys(mail);
	 WebElement d = driver.findElement(dep);
	    d.sendKeys(dpmt);
	    d.sendKeys(Keys.ENTER);
//	driver.findElement(dep).sendKeys(dpmt);
	driver.findElement(ilness).sendKeys(ill);
}
public void submit()
{
	driver.findElement(submit).click();
}
}
