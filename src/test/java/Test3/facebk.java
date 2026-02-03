package Test3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
//import io.github.bonigarcia.wdm.WebDriverManager;

public class facebk {
    public static void main(String[] args) {
        // Set the path to your ChromeDriver
       // System.setProperty("webdriver.chrome.driver", "/Users/priyankasivaraj/eclipse-workspace/SeleniumTest/target/chromedriver");
    	//WebDriverManager.chromedriver().setup();
        // Create a new ChromeDriver instance
        WebDriver driver = new EdgeDriver();
        String url = "https://www.facebook.com/";
        driver.get(url);
        driver.manage().window();
        // Open Google using get() method
       // driver.get("https://www.google.com/");

        // Print the title of the page
        System.out.println("Page Title: " + driver.getTitle());

        // Close the browser
        driver.quit();
    }
}


