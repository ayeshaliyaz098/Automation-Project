package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomePage {
WebDriver driver;
@FindBy(xpath="//*[@id=\"comp-m6ncwlr5\"]/div/div/form/div/div[2]/div/svg/path")
WebElement search;

@FindBy(xpath="//*[@id=\"comp-m6ncwlr5\"]/div/div/form/div/div[2]/div/svg/path")
WebElement sidearrow;

@FindBy(xpath="//*[@id=\"comp-lxwuucby1\"]/div/div/div/div/div/div/section/div/button")
WebElement loadmore;

//@FindBy(xpath="//*[@id=\"label-for-id_-29\"]/span[1]")
//WebElement sortby;

@FindBy(xpath="//*[@id=\"comp-m6ndnwzf\"]/div/div[1]/div[2]")
WebElement account;

@FindBy(xpath="//*[@id=\"comp-m6ndnwzf\"]/div/div[1]/div[2]")
WebElement myaccount;

@FindBy(xpath="//*[@id=\"display-name-id\"]")
WebElement displayname;

@FindBy(xpath="//*[@id=\"title-id\"]")
WebElement title;

@FindBy(xpath="//*[@id=\"298fe406-fca7-4c9e-838b-1b7dc1394646\"]")
WebElement firstname;

@FindBy(xpath="//*[@id=\"289587a5-f159-4e69-b616-c049500d1bce\"]")
WebElement lastname;

@FindBy(xpath="//*[@id=\"7b301388-3a5b-4747-9f30-9e908b3c80ce\"]")
WebElement phone;

@FindBy(xpath="//*[@id=\"TPASection_lkfq5ram\"]/div/div/div/div/div[2]/section/form/div[3]/div[4]/div/div/button[2]/span/div")
WebElement update;





	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this); 
	}


public void actions() {
	search.sendKeys("partywear");
	sidearrow.click();
	loadmore.click();
	account.sendKeys("Ayesha Liyaz");
	myaccount.click();
	displayname.sendKeys("Ayesha Liyaz");
	title.sendKeys("salwars");
	firstname.sendKeys("Ayesha");
	lastname.sendKeys("Liyaz");
	phone.sendKeys("4567899430");
	update.click();
	
	
	
	
	
	
	
}


}

