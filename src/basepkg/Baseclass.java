package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import pagepkg.CreatePage;

public class Baseclass {
	public static WebDriver driver;
	public CreatePage c;// page classname
	
	@BeforeClass
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		
	}
	@BeforeMethod
	public void mthd() {
		c=new CreatePage(driver); 

		
	}}



