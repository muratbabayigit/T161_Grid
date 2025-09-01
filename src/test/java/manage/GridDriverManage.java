package manage;

import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.io.CharArrayReader;
import java.net.MalformedURLException;
import java.net.URL;

public class GridDriverManage {
    static WebDriver driver;


    DesiredCapabilities capabilities=new DesiredCapabilities();

    public WebDriver setupChromeDriver(){
        capabilities.setPlatform(Platform.ANY);
        capabilities.setBrowserName("chrome");
        capabilities.setVersion("139.0.7258.155");
        ChromeOptions chromeOptions=new ChromeOptions();
        chromeOptions.merge(capabilities);

        try {
            driver= new RemoteWebDriver(new URL("http://192.168.1.5:4444"),new ChromeOptions());
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }


        return  driver;



    }
}
