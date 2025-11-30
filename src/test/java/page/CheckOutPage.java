package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CheckOutPage {
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"TPAMultiSection_lkfqzxwl\"]/div/div/div/div/main/main/aside/div/div/div[2]/button/span")
    WebElement checkout;
	 
	@FindBy(xpath="//*[@id=\"form-field-input-f845502f-b248-4c86-c784-9a7e5111c9fb-TPAMultiSection_liwjr2ck-dc417a9b\"]")
	WebElement firstname;
	
	@FindBy(xpath="//*[@id=\"form-field-input-d7a77011-2501-4b61-2141-5ba30e8a3b1e-TPAMultiSection_liwjr2ck-dc417a9b\"]")
	WebElement lastname;
	
	@FindBy(xpath="//*[@id=\"form-field-input-8ec4abfb-80a4-4097-973d-f07a55484fa7-TPAMultiSection_liwjr2ck-\"]")
    WebElement phone;
	
	@FindBy(xpath="//*[@id=\"form-field-input-5e2931e3-2bfe-4947-ec28-69788a4ece89-TPAMultiSection_liwjr2ck-eb42bc72\"]")
	WebElement country;
	
	@FindBy(xpath="//*[@id=\"form-field-input-9436040b-5aec-4f0e-2e04-c3d6a11e8ba9-TPAMultiSection_liwjr2ck-eb42bc72\"]")
	WebElement adress;
	
	@FindBy(xpath="//*[@id=\"form-field-input-551ca1cf-452e-4b62-8e7c-da72520a1962-TPAMultiSection_liwjr2ck-eb42bc72\"]")
	WebElement city;
	
	@FindBy(xpath="//*[@id=\"form-field-input-255f10a0-4fe6-4fd2-bda1-99b90dabdd49-TPAMultiSection_liwjr2ck-eb42bc72\"]")
	WebElement region;
	
	@FindBy(xpath="//*[@id=\"form-field-input-749344b6-82f2-413f-d29f-6dc2a4657c99-TPAMultiSection_liwjr2ck-eb42bc72\"]")
	WebElement pincode;
	
	@FindBy(xpath="//*[@id=\"TPAMultiSection_liwjr2ck\"]/div/div/div/div/div/div[2]/section[1]/div/div[2]/div[1]/div[2]/div[2]/button")
    WebElement saveandcontinuebtn;
	
	
	
	public CheckOutPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	 
	public void givevalues() {
		checkout.click();
		firstname.sendKeys("Ayesha");
		lastname.sendKeys("Liyaz");
		phone.sendKeys("12345678");
		
		Select dropdown =new Select(country);
		dropdown.selectByIndex(0);
		
		adress.sendKeys("13/47 afganistan");
		city.sendKeys("Kabul");
		region.sendKeys("South Asia");
		pincode.sendKeys("347701");
		saveandcontinuebtn.click();
		
	}
}
