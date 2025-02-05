package Com.Locators;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebElement;

import Com.Base_class.Base_class;

public class D_TC_104 extends Base_class{
	public D_TC_104(WebDriver xdriver) {
		D_TC_104.driver=xdriver;
		PageFactory.initElements(driver, this);
}
	@FindBy(id = "radiobutton_0")
	public WebElement radio_buttton;
	
	@FindBy(id = "continue")
	public WebElement contineu_button;
	
	@FindBy(id = "first_name")
	public WebElement first_name;
	
	@FindBy(id = "last_name")
	public WebElement last_name;
	
	@FindBy(id = "address")
	public WebElement billing_address;
	
	@FindBy(id = "cc_num")
	public WebElement card_number;
	
	@FindBy(id = "cc_cvv")
	public WebElement CVV_number;
	
	@FindBy(id = "book_now")
	public WebElement book_now_button;
	
	@FindBy(id = "logout")
	public WebElement logout;
	
	
	
	
	
	
	
	
}
