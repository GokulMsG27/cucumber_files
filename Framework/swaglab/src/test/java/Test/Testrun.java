package Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Page {
        private static WebDriver driver=null;
        
        public static void runpare()
        {
        	WebDriver driver = new ChromeDriver();
        	  driver.get("");
        	  Page p=new Pages(driver);
        	  p.enterUN("adasd");
        	  p.enterPW("asdasd");
        	  
        	}
     public static void main(String[] args) {
		runpare();
	}
}
