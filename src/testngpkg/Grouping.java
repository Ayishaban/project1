package testngpkg;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Grouping {
	@BeforeTest
	public void setUp() {
		System.out.println("browser open");
	}
	@BeforeMethod
	public void urlloading() {
		System.out.println("url loading");
	}
	@Test(groups = {"smoke"})
	public void test1()
	{
		System.out.println("test1");
	}
	@Test(groups = {"sanity","smoke"})
	public void test2()
	{
		System.out.println("test2");
	}
	@Test(groups = {"regression"})
	public void test3()
	{
		System.out.println("test3");
	}
	@Test(groups = {"sanity"})
	public void test4()
	{
		System.out.println("test4");
	}
	@AfterTest
	public void tearDown() {
		System.out.println("browser close");
	}

}

	

