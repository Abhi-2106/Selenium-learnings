package seleniumbasics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class launchchrome {
    public static void main (String args []) throws InterruptedException {
        //Browser driver
 System.setProperty("webdriver.chrome.driver","C:\\Users\\abhishek.batham\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
    //create chrome instance
        WebDriver driver = new ChromeDriver();


 //open application
        driver.get("https:www.youtube.com");
        //maximize browser
        driver.manage().window().maximize();
        //wait 10 sec
        Thread.sleep(10000);

        driver.close();

    //System.out.println("Learn Selenium Basics");

    }
}

