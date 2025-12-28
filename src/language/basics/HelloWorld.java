package language.basics;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.logging.Logger;

public class HelloWorld {

	public static void main(String[] args) throws FileNotFoundException {
		System.out.println("RADHA RADHA");
        System.out.println("Hello World");
        System.out.print("Hi..Good Morning");
        System.out.println();
        
        //Formatted statements
        System.out.println("Snehal is completed B tech her Employee id is 1234 & her VISA status is true");
        System.out.printf("%s is completed B tech her Employee id is %d & her VISA status is %b", "Snehal", 1234, true);
        System.out.println();
        
        //Print Error Messages
        System.out.println("There is an error in Line no. 18");
        System.err.println("There is an error in Line no. 18");
        System.out.println();
        
        //Print the Logs
        Logger logger = Logger.getLogger("Hello World");
        logger.info("Program is going well");
        System.out.println();
        logger.warning("There is an error in line no. 27");
        
        // Export the logs into txt file
        PrintWriter logs = new PrintWriter("C:\\AutomationTraining\\JavaTraining\\HelloWorld.txt");
        logs.println("Line no. 25 executed suceesfully");
        logs.println("Line no. 24 executed sucessfully");
        logs.println("Line no 34 having issues");
        logs.close();
       
	}

}
