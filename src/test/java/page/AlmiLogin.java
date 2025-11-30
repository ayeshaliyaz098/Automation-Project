package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AlmiLogin {

	WebDriver driver;
	@FindBy(xpath="/html/body/div[1]/div/div[3]/div/header/div[3]/div[2]/div/div/div[5]/div/div/div/button/span")
	WebElement login;
	

	@FindBy(xpath="//*[@id=\"input_input_emailInput_SM_ROOT_COMP1084\"]")
	WebElement email;
	
	
	@FindBy(xpath="//*[@id=\"input_input_passwordInput_SM_ROOT_COMP1084\"]")
	WebElement password;
	
	
	@FindBy(xpath="//*[@id=\"okButton_SM_ROOT_COMP1084\"]/button")
	WebElement logbtn;
	
	public AlmiLogin(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		}
	public void Login() { 
		login.click();
		
	}
	public void userLogin() {
		email.sendKeys("ayeshaliyaz001@gmail.com");
		password.sendKeys("multitasking67");
		logbtn.click();
	}
	
	
	
}
