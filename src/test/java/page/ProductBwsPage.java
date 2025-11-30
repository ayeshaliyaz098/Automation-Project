package page;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class ProductBwsPage {
	
public ProductBwsPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
	
		// TODO Auto-generated constructor stub
	}

WebDriver driver;

@FindBy(xpath="//*[@id=\"comp-lqxsvw1r5\"]/div/div/div/div/div/div/section/div/ul[1]/li[4]/div/div/a/div/div/div[2]/div/wow-image/img")
WebElement clickonproduct;

@FindBy(xpath="//*[@id=\"TPAMultiSection_lkfqzwgq\"]/div/div/div/div/article/div[1]/div[2]/nav/div[2]/a[2]")
WebElement nextbtn;

@FindBy(xpath="//*[@id=\"TPAMultiSection_lkfqzwgq\"]/div/div/div/div/article/div[1]/div[2]/nav/div[2]/a[1]")
WebElement prevbtn;

@FindBy(xpath="//*[@id=\"opt-20\"]/span[1]")
WebElement size;

//@FindBy(xpath="//*[@id=\"TPAMultiSection_lkfqzwgq\"]/div/div/div/div/article/div[2]/section[2]/div[5]/div[1]/div/div[4]/div/div/fieldset/div/div/div/input")
//WebElement quantity;

@FindBy(xpath="//*[@id=\"popover_p6yerffg8\"]/div/fieldset/div/button[2]/svg/path")
WebElement plusbtn;

@FindBy(xpath="//*[@id=\"popover_p6yerffg8\"]/div/fieldset/div/button[2]/svg/path")
WebElement minusbtn;

@FindBy(xpath="//*[@id=\"TPAMultiSection_lkfqzwgq\"]/div/div/div/div/article/div[2]/section[2]/div[5]/div[2]/div/button")
WebElement addtocartbtn;

public void todo() {
	clickonproduct.click();
	nextbtn.click();
	prevbtn.click();
	
	Select sizetoorder =new Select(size); 
	sizetoorder.selectByIndex(0);
	
	plusbtn.click();
	minusbtn.click();
	addtocartbtn.click();
	
	
	
	
	
}

}






