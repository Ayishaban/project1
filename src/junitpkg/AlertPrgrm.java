package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPrgrm {
ChromeDriver driver;
@Before
public void setUp() {
	driver=new ChromeDriver();
	driver.get("file:///C:/Users/ayish/OneDrive/%E3%83%89%E3%82%AD%E3%83%A5%E3%83%A1%E3%83%B3%E3%83%88/.html");
}
@Test
public void alertHandling() {
	driver.findElement(By.xpath("/html/body/input[1]")).click();
	Alert a=driver.switchTo().alert();
	String alerttext=a.getText();
	a.accept();
	System.out.println("alert text="+alerttext);
//	a.dismiss(); // to cancel the alert
	driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("abc");
	driver.findElement(By.xpath("/html/body/input[3]")).sendKeys("abc1234");

	
}

}
