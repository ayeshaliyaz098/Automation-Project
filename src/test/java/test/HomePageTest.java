package test;

import org.testng.annotations.Test;

import base.AlmiBase;

public class HomePageTest extends AlmiBase {
	@Test(priority=1)
	public void Homevalues() {
		H1.actions();
		
		
	} 

}
