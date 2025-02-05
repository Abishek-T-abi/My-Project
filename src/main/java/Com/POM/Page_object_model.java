package Com.POM;

import org.openqa.selenium.WebDriver;

import Com.Base_class.Base_class;
import Com.Locators.A_Login_page;
import Com.Locators.B_TC_102;
import Com.Locators.D_TC_104;

public class Page_object_model extends Base_class  {
	public Page_object_model(WebDriver driver) {
		Page_object_model.driver=driver;


}
	public A_Login_page A_Login_page;
	public A_Login_page getA_Login_page() {
		if (A_Login_page== null) {
			A_Login_page= new A_Login_page(driver);
		}
		return A_Login_page;
}
public B_TC_102 C_TC_102;
public B_TC_102 getC_TC_102() {
	if (C_TC_102== null) {
		C_TC_102= new B_TC_102(driver);
	}
	return C_TC_102;

}
public D_TC_104 E_TC_104;
public D_TC_104 getE_TC_104() {
	if (E_TC_104== null) {
		E_TC_104= new D_TC_104(driver);
	}
	return E_TC_104;
}
}

