package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
		features="src/main/java/feature/TagsTest.feature",
		glue="StepDef",
		tags="@smoke or @regression",
		monochrome=true
		
		)
public class TagsTest extends AbstractTestNGCucumberTests{

}
