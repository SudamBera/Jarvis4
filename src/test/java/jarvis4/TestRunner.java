package jarvis4;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/resources/Features", glue="com.jarvis.stepdefinitions")
public class TestRunner extends AbstractTestNGCucumberTests{

}
