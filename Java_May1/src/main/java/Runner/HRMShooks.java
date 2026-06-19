package Runner;
 
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
 
@CucumberOptions(
		features = "src/main/java/feature/HRMS.feature",
		glue={"StepDef", "hooks"},
		tags = "@Smoke",
		plugin= {"pretty","html:target/HRMS2.html"}
		)
public class HRMShooks extends AbstractTestNGCucumberTests{
 
}