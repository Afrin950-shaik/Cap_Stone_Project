package Runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
 
@CucumberOptions(
		features = "src/main/java/feature/HRMS.feature",
		glue="StepDef", 
monochrome=true
		)
public class HRMSRunner extends AbstractTestNGCucumberTests{
 
}