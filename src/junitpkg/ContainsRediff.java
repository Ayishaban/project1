package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ContainsRediff {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver= new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	@Test
	public void register() 
	{
		driver.findElement(By.xpath("//input[contains(@name,'login')]")).sendKeys("gfdfsrf");
		driver.findElement(By.xpath("//input[contains(@name,'confirm_passwd')]")).sendKeys("ayisha");	
	}

}
