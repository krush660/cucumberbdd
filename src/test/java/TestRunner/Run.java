package TestRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = {".//Feature/LoginFeature.feature"},
    glue = "StepDefinition",
    monochrome = true,
    dryRun = false,
    tags = "@Sanity or @regression",   // ✅ Change to "and" if you want both
    plugin = {  "pretty","html:target/cucumber-reports/reports_html.html"
    }
)
public class Run {
}
