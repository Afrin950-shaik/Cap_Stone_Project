package Runner;

import org.junit.runner.RunWith;

import io.cucumber.testng.CucumberOptions;

//@RunWith(Cucumber.class)
@CucumberOptions(
		features="src/main/java/Feature/Tester.feature",
		glue="StepDef", monochrome=true,tags="@Smoke"
		)
public class TesterRunner {
	
 
}