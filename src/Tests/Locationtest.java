package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Pages.Locationpage;

public class Locationtest {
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
		Locationpage ob=new Locationpage(driver);
		ob.findloc("BMC kalamassery");
	}
}
