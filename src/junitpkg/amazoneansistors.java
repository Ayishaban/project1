package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class amazoneansistors {
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
	}
	@Test
	public void search() {
		driver.findElement(By.xpath("//form[@id='nav-search-bar-form']/div[2]/div/input")).sendKeys("phones");
		driver.findElement(By.xpath("//span[@id='nav-cart-count']")).click();
		driver.findElement(By.xpath("//div[@id='nav-xshop']/ul/li[3]/div/a")).click();
		driver.findElement(By.xpath("//a[@id='nav-hamburger-menu']")).click();
		
		
	}

}
