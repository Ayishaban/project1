package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.Fbloginpage;


public class FbloginTest  extends Baseclass{
	
	
	
	@Test
	public void logintest()
	{
		Fbloginpage loginpage=new Fbloginpage(driver);
		loginpage.setValues("abc12@gmail.com", "abc123");
		loginpage.loginclick();
	}

}
