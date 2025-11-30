package test;

import org.testng.annotations.Test;

import base.AlmiBase;

public class AlmiLoginTest extends AlmiBase {
	
	
@Test(priority=1)
public void Loginvalues() {
	L1.Login();
	L1.userLogin();
	
	
}
}
