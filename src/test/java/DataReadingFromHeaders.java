import io.github.bonigarcia.wdm.WebDriverManager;
import org.bouncycastle.crypto.io.SignerOutputStream;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class DataReadingFromHeaders {


    public WebDriver driver;


    @BeforeMethod
    public void setup(){
        //WebDriverManager.chromedriver().setup();
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

    }
    @Test
    public void testing(){
        WebDriverWait waits = new WebDriverWait(driver, Duration.ofSeconds(60));
        driver.get("https://www.w3schools.com/html/html_tables.asp");
        driver.findElement(By.xpath("//*[@id=\"main\"]/div[3]/div"));

        List<WebElement> headers = driver.findElements(By.xpath("//*[@id=\"main\"]/div[3]/div/table/tbody/tr/th"));

        for(WebElement header :headers){
            System.out.print(header.getText());
        }

        List<WebElement> Rows = driver.findElements(By.xpath("//*[@id=\"main\"]/div[3]/div/table/tbody/tr"));
        for (int i=1; i<Rows.size();i++){

            List<WebElement> columns = driver.findElements(By.xpath("//*[@id=\"main\"]/div[3]/div/table/tbody/tr/td"));

            for (WebElement column :columns){
                System.out.print(column.getText());
            }
        }



    }
}
