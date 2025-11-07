package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.Baseclass;

public class CreatepageTest extends Baseclass{
	@Test
	public void createpageTest() {
		c.createpagelink();
	String actualtitle=c.titleverification();
	Assert.assertEquals(actualtitle, "Facebook");
		
	}
	@Test
	public void signup() {
		c.signupclick();
	}
	@Test
	public void contentverificationTest() 
	{
		String source=c.contentverification();
		Assert.assertTrue(source.contains("Create a Page"));
	}
	@Test
	public void linkcountTest() {
		int count=c.linkcount();
		Assert.assertTrue(count==20);
	}
}

			
		
				
			
			
		
		
			
			
	
	
		
	
		
	
	
		
	


