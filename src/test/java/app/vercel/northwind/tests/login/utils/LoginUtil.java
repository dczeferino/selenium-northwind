package app.vercel.northwind.tests.login.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginUtil {

    public static void realizarLogin(WebDriver driver) {

        WebElement email = driver.findElement(By.name("email"));
        WebElement senha = driver.findElement(By.name("password"));
        WebElement botao = driver.findElement(
                By.cssSelector("[data-testid='login-button']")
        );

        email.sendKeys(TestData.EMAIL_VALIDO);
        senha.sendKeys(TestData.SENHA_VALIDA);
        botao.click();

        WaitUtil.aguardarUrl(driver, "products");
    }
}
