package testngpkg;

import org.openqa.selenium.By;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Assertionprgm {

		ChromeDriver driver;
		@BeforeTest
		public void setuP() {
			driver=new ChromeDriver();
			driver.get("https://www.ebay.com/");
		}
		
		@Test
		public void test() {
			String actualtitle=driver.getTitle();
			String exp="Ebay";
			Assert.assertEquals(actualtitle, exp,"title verification faild");
		}
		@Test
		public void logo() {
			boolean log=driver.findElement(By.xpath("//*[@id=\"gh-logo\"]")).isDisplayed();
			Assert.assertTrue(log);
			
			
			
		}
		@Test
		public void searchtitle() {
			String text=driver.findElement(By.xpath("//*[@id=\"gh-search-btn\"]/span")).getText();
			
			String exp="Search";
			
		Assert.assertEquals(text, exp,"button verification");
			
	}
	}


