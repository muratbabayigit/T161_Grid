package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

public class Grid01 {

    static WebDriver driver;

    @Test
    public void Grid01_Chrome() throws MalformedURLException {
        //driver = new ChromeDriver();
         driver= new RemoteWebDriver(new URL("http://192.168.1.5:4444"),new ChromeOptions());

         //Localde çalışan web driver'ı remotta çalışacak driver'a çevirdik
        // Bu işlem sırasında hangi node 'daki driver'ın çalışacağını da belirliyoruz (:4444)
        // Aynı zamanda o node içinde hangi browser türünün çalışacağına da karar verdik

        driver.get("https://www.babayigit.net/");
        System.out.println(driver.getTitle());
        driver.quit();


    }

    @Test
    public void Grid01_Edge() throws MalformedURLException {
        //driver = new ChromeDriver();
        driver= new RemoteWebDriver(new URL("http://192.168.1.5:4444"),new EdgeOptions());

        //Localde çalışan web driver'ı remotta çalışacak driver'a çevirdik
        // Bu işlem sırasında hangi node 'daki driver'ın çalışacağını da belirliyoruz (:4444)
        // Aynı zamanda o node içinde hangi browser türünün çalışacağına da karar verdik

        driver.get("https://www.babayigit.net/");
        System.out.println(driver.getTitle());
        driver.quit();


    }
}
