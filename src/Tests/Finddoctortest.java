package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Pages.Finddoctorpage;

public class Finddoctortest {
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
	public void testlogin() 
	{
		Finddoctorpage ob=new Finddoctorpage(driver);
		ob.search("Arun Bal");
	}
}
