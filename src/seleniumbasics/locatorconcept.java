package seleniumbasics;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.sql.SQLOutput;
import java.time.Duration;
import java.util.Set;

public class locatorconcept {
    public static void main(String[] args) {
        //System.setProperty("webdriver.chrome.driver","C:\\Users\\abhishek.batham\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        //create chrome instance
        WebDriver driver = new ChromeDriver();
        //open application
        driver.get("https://www.irctc.co.in/nget/profile/user-registration");

//        Alert alert= driver.switchTo().alert();
//        alert.getText("Show notification");
//        alert.accept();


        driver.findElement(By.xpath("//button[@type='submit' and @class ='btn btn-primary']")).click();
        //alert accept
//        Alert alert = driver.switchTo().alert();
//        String alertText = alert.getText();
//        System.out.println(alertText);
//        alert.accept();
//        alert = driver.switchTo().alert();
//        alert.accept();


        //Wait for alert
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.alertIsPresent());
//// Switch and accept alert
//        Alert alert = driver.switchTo().alert();
//        alert.accept();


//        String mainWindow = driver.getWindowHandle();
//        Set<String> handles = driver.getWindowHandles();
//        for(String handle: handles)
//            if (!handle.equals(mainWindow)) {
//                driver.switchTo().window(handle);
//                // Interact with popup here
//                driver.close();
//                driver.switchTo().window(mainWindow);
//            }

        driver.findElement(By.xpath("//*[@id=\"userName\"]")).sendKeys("Abhi");
        driver.findElement(By.xpath("//*//*[@id=\"fullName\"]")).sendKeys("Test");
        driver.findElement(By.xpath("//*[@id=\"usrPwd\"]")).sendKeys("Test@123");
        driver.findElement(By.xpath("//*[@id=\"cnfUsrPwd\"]")).sendKeys("Test@123");
        driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("test@gmail.com");
        driver.findElement(By.xpath("//*[@id=\"mobile\"]")).sendKeys("9876543210");
        driver.close();
    }
}
