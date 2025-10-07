package TestRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features="./Feature/Dropdown.feature",
		glue= {"Stepdefination"}
		
		
		
		)

public class DropdownTestrunner {
    
}
