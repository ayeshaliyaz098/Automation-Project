package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AddToCart {
WebDriver driver;

@FindBy(xpath="//*[@id=\"TPAMultiSection_lkfqzwgq\"]/div/div/div/div/article/div[2]/section[2]/div[5]/div[2]/div/button")
WebElement addtocart;

@FindBy(xpath="//*[@id=\"comp-m4tpucbk\"]/div/div/div/main/div[2]/section/div/div[4]/button/span")
WebElement viewcartoption;

@FindBy(xpath="//*[@id=\"TPAMultiSection_lkfqzxwl\"]/div/div/div/div/main/main/aside/div/div/div[1]/div/div/dt/div/button")
WebElement estimatedeliver;

@FindBy(xpath="//*[@id=\"root\"]/div/div/div/div/form/div[2]/div/div/div[1]/div/div/input")
WebElement countrydrp;

@FindBy(xpath="//*[@id=\"root\"]/div/div/div/div/form/div[3]/input")
WebElement zipcode;

@FindBy(xpath="//*[@id=\"root\"]/div/div/div/div/form/div[4]/button/div")
WebElement updatebtn;

@FindBy(xpath="//*[@id=\"TPAMultiSection_lkfqzxwl\"]/div/div/div/div/main/main/aside/div/div/div[2]/button/span")
WebElement checkoutbtn;

public AddToCart(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
}

public void passvalues() {
	addtocart.click();
	viewcartoption.click();
	estimatedeliver.click();
	
	Select dropdown =new Select(countrydrp);
	dropdown.selectByIndex(0); 
	
	zipcode.sendKeys("347701");
	updatebtn.click();
	checkoutbtn.click();
	
	
	
	
}





}
