package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/main/java/feature/HRMS.feature",
    glue = "StepDef",
    plugin = {"pretty", "html:target/cucumber-report.html"},
    tags = "@Smoke"
)
public class HRMSPOMRunner extends AbstractTestNGCucumberTests {
}
