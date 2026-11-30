package Cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//cucumber-> TestNG,junit

@CucumberOptions(features = "src/test/java/Cucumber", glue = "rahulshettyacademy.stepDefinitions", monochrome = true, tags = "@ErrorValidation", 
plugin = {"html:target/cucumber.html" })
public class TestNGTestRunner extends AbstractTestNGCucumberTests {

}
//mvn test -PCucumberTests

//to run jenkins port--java -jar jenkins.war -httpport=8080