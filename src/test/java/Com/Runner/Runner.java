package Com.Runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
@RunWith(Cucumber.class)
@CucumberOptions(features = "src\\test\\java\\Com\\Feature",glue = "Com.Steps_definition",dryRun = !true,
plugin = "html:target\\Report\\Adactin_Hotel_Application.html")
public class Runner {

}
