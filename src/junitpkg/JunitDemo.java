package junitpkg;


import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class JunitDemo {
ChromeDriver driver;
@Before
public void setUp() {
	driver=new ChromeDriver();
	driver.get("https://www.linkedin.com");
}
@Test
public void titleVerification() {
	String actualtitle=driver.getTitle();
	String exp="Linkedin";
	if(actualtitle.equals(exp))
	{
		System.out.println("pass");
	}
	else
	{
		System.out.println("fail");
	}
	}
	@Test
	public void textVerification() {
		String source=driver.getPageSource();
		if (source.contains("create account"))
		{
			System.out.println("text is present");
		}
		else {
			System.out.println("text is not present");
		}
			
	
}
@After
public void close()
{
	driver.quit();
}
}
