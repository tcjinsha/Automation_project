package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Pages.Appointmentpage;



public class Appointmenttest {
	WebDriver driver;
	@BeforeTest
	public void setup()
	{   ChromeOptions options=new ChromeOptions();   
		options.addArguments("--remote-allow-origins=*");
		driver=new ChromeDriver(options);
	}
	@BeforeMethod
	public void loadurl()
	{
		driver.get("https://www.amritahospitals.org/kochi");
		driver.manage().window().maximize();
	}
	@Test
	public void testlogin() throws Exception
	{
		Appointmentpage ob=new Appointmentpage(driver);
		ob.appointment();
		ob.setvalues("anagha", "raj","AMR345","25","Female","24092025","abc house","British India Occean Teritory","680221","9786543212","anagha@gmail.com","Adult Cardiology","fever");
		ob.submit();
	}
	}

