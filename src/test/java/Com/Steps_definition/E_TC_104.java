package Com.Steps_definition;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import Com.Base_class.Base_class;
import Com.POM.Page_object_model;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class E_TC_104 extends Base_class{
	Page_object_model obj= new Page_object_model(driver);
	public static JavascriptExecutor js = (JavascriptExecutor) driver;
	
	
	@Given("the user naviagte to the payment gateway page")
	public void the_user_naviagte_to_the_payment_gateway_page() throws InterruptedException {
	    Thread.sleep(2000);
	    elementclick(obj.getE_TC_104().radio_buttton);
	    Thread.sleep(1000);
	    elementclick(obj.getE_TC_104().contineu_button);
	}
	@Then("the user enter the first name as {string}")
	public void the_user_enter_the_first_name_as(String string) {
		WebElement element1 = driver.findElement(By.id("first_name")); 
	    js.executeScript("arguments[0].scrollIntoView();", element1);
	    sendkeys(obj.getE_TC_104().first_name, string);
	}
	@Then("the user enter Last name as {string}")
	public void the_user_enter_last_name_as(String string) {
	    sendkeys(obj.getE_TC_104().last_name, string);
	}
	@Then("the user enter the billing address as {string}")
	public void the_user_enter_the_billing_address_as(String string) {
	    sendkeys(obj.getE_TC_104().billing_address, string);
	}
	@Then("the user enter the credit card number as {string}")
	public void the_user_enter_the_credit_card_number_as(String string) {
	    sendkeys(obj.getE_TC_104().card_number, string);
	}
	@Then("the user select the card type")
	public void the_user_select_the_card_type() {
		Select sc= new Select(driver.findElement(By.id("cc_type")));
	    sc.selectByValue("OTHR"); 
	}
	@Then("the user select the expiry month")
	public void the_user_select_the_expiry_month() {
		Select sc= new Select(driver.findElement(By.id("cc_exp_month")));
	    sc.selectByValue("7");
	}
	@Then("the user select the expiry year")
	public void the_user_select_the_expiry_year() {
		Select sc= new Select(driver.findElement(By.id("cc_exp_year")));
	    sc.selectByValue("2025");
	}
	@Then("the user enter the CVV number as {string}")
	public void the_user_enter_the_cvv_number_as(String string) {
	    sendkeys(obj.getE_TC_104().CVV_number, string);
	}
	@Then("the user click the Book now button")
	public void the_user_click_the_book_now_button() {
	    elementclick(obj.getE_TC_104().book_now_button);
	}
	@Then("the user verify that the hotel book sucessfully")
	public void the_user_verify_that_the_hotel_book_sucessfully() throws InterruptedException {
	   Thread.sleep(6000);
	    WebElement element1 = driver.findElement(By.xpath("(//input[@type='button'])[2]")); 
	    js.executeScript("arguments[0].scrollIntoView();", element1);
	    WebElement element = driver.findElement(By.id("order_no"));
	    boolean displayed = element.isDisplayed();
	    System.out.println("Hotel Booked Sucessfully:"+ displayed);
	}
	@Then("the user click the Logout button")
	public void the_user_click_the_logout_button() {
	    elementclick(obj.getE_TC_104().logout);
	}

}
