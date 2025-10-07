package TestRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

       @RunWith(Cucumber.class)
       @CucumberOptions(
    		   features="./Feature/FaceBook.feature",
    		   glue= {"TestRunner"}
    		   
    		   )
       
       
   public class Instlogintestrunner {

	
	

	

}
