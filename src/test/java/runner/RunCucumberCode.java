package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(features="Scenarios" ,
glue="stepDefinition",
plugin="html:./Cucumber/CucumberReport/report1.html",
tags = "@positive",
dryRun= false)  // it will execute the code --- 
//if it is true then it will check the definition is there or not against feature file
//and it will not execute the code it will show if any definition is missing in the file



public class RunCucumberCode extends AbstractTestNGCucumberTests{
	
	

}
