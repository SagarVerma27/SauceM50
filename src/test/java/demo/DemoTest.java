package demo;

import org.testng.annotations.Test;

public class DemoTest 
{
	@Test (groups= "Smoke")
	public void movieTest()
	{
		System.out.println("Avatar");
		System.out.println("Toxic");
	}

}
