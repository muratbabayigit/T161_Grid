package stepdefinitions;

import manage.GridDriverManage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class Grid02 {

    GridDriverManage manage=new GridDriverManage();
    static WebDriver driver;

    @Test
    public void chromeTest(){

        driver=manage.setupChromeDriver();
        driver.get("https://www.babayigit.net/");
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
        driver.quit();
    }
}
