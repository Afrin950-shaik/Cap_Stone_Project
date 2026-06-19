package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/main/java/feature",
    glue = {"StepDef"},
    plugin = {
            "pretty",
            "html:target/JPetReport.html"
    },
    monochrome = true
)

public class JpetStoreRunner extends AbstractTestNGCucumberTests {

}