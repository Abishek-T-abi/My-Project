package Com.Base_class;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Base_class {
public static WebDriver driver;
    
	public static WebDriver browserlaunch(String browser) throws InterruptedException {
		if (browser.equalsIgnoreCase("chrome")) {
			System.setProperty("webdriver.chrome.driver", ".src\\main\\java\\chromedriver.exe");
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			Thread.sleep(3000);
		} else if (browser.equalsIgnoreCase("edge")) {
			System.setProperty("webdriver.edge.driver", "src\\test\\resource\\Com\\driver\\msedgedriver.exe");
			driver = new EdgeDriver();
			driver.manage().window().maximize();
		}
		return driver;
	}
	private WebElement WebElement;
    public void geturl(String url) {
		driver.get(url);
	}
    public void visibilitywait(WebElement element) {
    	WebDriverWait wb = new WebDriverWait(driver, 30);
		wb.until(ExpectedConditions.visibilityOf(element));

	}
	public  void elementclick(WebElement element) {
		element.click();
    }
	public void sendkeys(WebElement element, String value) {
	element.sendKeys(value);
	}
	public static String gettitle(WebElement element) {
		String title = null;
		try {
			title = driver.getTitle();
		} catch (Exception e) {
			System.out.println("element:"+ e.getMessage());
		}
		return title;
	}
	public void clear(WebElement element) {
	  element.clear();

	}
	public void window_handle(String exp_win) {
		   Set<String> windowHandles = driver.getWindowHandles();
		   for(String id: windowHandles) {
			   String title = driver.switchTo().window(id).getTitle();
			   if (title.equals(exp_win)) {
				break;
			}
			   }}
	
	

}