package testngpkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



public class RishiHerbal {
ChromeDriver driver;

@BeforeTest
public void setUp() {
	driver=new ChromeDriver();
	driver.get("https://rishiherbalindia.linker.store/");
}
@Test(priority=1)
public void logo() {
	WebElement logo=driver.findElement(By.xpath("//*[@id=\"logo\"]/a/img"));
	if(logo.isDisplayed()) {
		System.out.println("logo is displayed");
	}
	else {
		System.out.println("logo is not displayed");
	}
	
}
@Test(priority=2)
public void Linkcount() {
	List<WebElement>links=driver.findElements(By.tagName("a"));
	System.out.println("total no.of link="+links .size());
}
@Test(priority=3)
	public void testverication() {
	String source=driver.getPageSource();
	
	if(source.contains("HEALTH")) {
		System.out.println("is present");
	}
	else {
		System.out.println("not present");
	}
	  
	
	
}
//@Test(priority=4)
//public void skin() throws InterruptedException{
//	driver.findElement(By.xpath("//*[@id=\"content\"]/div[1]/div[1]/img")).click()	;
//	Thread.sleep(2000);
//	
//}




}
