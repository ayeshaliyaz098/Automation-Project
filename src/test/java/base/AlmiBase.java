package base;



import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import page.AlmiLogin;
import page.HomePage;
import page.ProductBwsPage;
import page.AddToCart;
import page.CheckOutPage;


public class AlmiBase {
public static WebDriver driver;
public AlmiLogin L1;
public HomePage H1;
public ProductBwsPage P1;
public AddToCart C1; 
public CheckOutPage O1;



@BeforeTest 
public void setUp() { 
//	driver=new WebDriver();  
	driver.get("https://www.almirahcouture.com/");
	driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration .ofSeconds(30));

}
@BeforeMethod
public void methd(Method method) {
	L1=new AlmiLogin(driver);
	H1=new HomePage(driver);
	P1=new ProductBwsPage(driver);
	C1=new AddToCart(driver);
	O1=new CheckOutPage(driver);
	
	
	
	
	
	
	
}


}
