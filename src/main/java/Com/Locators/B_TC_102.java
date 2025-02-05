package Com.Locators;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebElement;

import Com.Base_class.Base_class;

public class B_TC_102 extends Base_class{
	public B_TC_102(WebDriver xdriver) {
		B_TC_102.driver=xdriver;
		PageFactory.initElements(driver, this);

}
	@FindBy(xpath = "//td[text()='Search Hotel ']")
	public WebElement page_title;
	
	@FindBy(id = "datepick_in")
	public WebElement check_in_date;
	
	@FindBy(id = "datepick_out")
	public WebElement check_out_date;
	
	@FindBy(xpath = "//input[@type='submit']")
	public WebElement Search_button;
	
}
