package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkValidation {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
	}
	@Test
	public void test() {
		List<WebElement> li=driver.findElements(By.tagName("a"));
		System.out.println("total no.of links="+li.size());
		for(WebElement ele:li) {
			String link=ele.getAttribute("href");
			//String linktext=ele.getText();
		 	//System.out.println("link=+link+"------"");
			verifylink(link);
		}
	}


	private void verifylink(String link) {
		try {
			URI ob=new URI(link);
		HttpURLConnection con=	(HttpURLConnection)ob.toURL().openConnection();
		con.connect();
		int code=con.getResponseCode();
		if(code==200) 
		{
			System.out.println("succesfull---"+link);
		
		}
		else if(code==404) {
			
		
		System.out.println("brokenklink---"+link);
		}
		else
		{
			System.out.println("other respondscode");
		}
		
		
	}
	catch(Exception e) 
	{
		System.out.println(e.getMessage());
	}
	
	}
}
