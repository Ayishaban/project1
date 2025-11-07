package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Rediffmail {
ChromeDriver driver;
@Before
public void setUp() {
	driver=new ChromeDriver();
	driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
}
@Test
public void register() {
	driver.findElement(By.xpath("//form[@name='register_mail']/div/div[2]/input")).sendKeys("fullnameaysh");
	driver.findElement(By.xpath("//form[@name='register_mail']/div/div[3]/div/input")).sendKeys("ayisha1210");
	driver.findElement(By.xpath("//form[@name='register_mail']/div/div[6]/div/input")).sendKeys("aysh123");
}
}
