package app.vercel.northwind.tests.login.base;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BaseTest {

    protected final String  baseurl = "https://northwind-test-platform.vercel.app/";
    protected WebDriver driver;

    @BeforeEach
    public void setUp(){
        //desativa log que apresenta no terminal
        System.setProperty("webdriver.chrome.selentOutput", "true");
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);

        //inicia o webdriver e referencia na classe LoginTest
        driver = new ChromeDriver();
        //referencia
        driver.get(baseurl);

        //tempo de espera para encontrar um elemente. Implicit Wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
    }

    @AfterEach
    public final void tearDown() {
        WebDriver currentDriver = driver;
        driver = null;
        if (currentDriver != null) {
            currentDriver.quit();
        }
    }
}
