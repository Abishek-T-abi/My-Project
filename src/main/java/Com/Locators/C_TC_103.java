package Com.Locators;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import Com.Base_class.Base_class;

public class C_TC_103 extends Base_class{
	public C_TC_103(WebDriver xdriver) {
		C_TC_103.driver=xdriver;
		PageFactory.initElements(driver, this);

}

}
