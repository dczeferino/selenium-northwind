package app.vercel.northwind.tests.login.utils;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import org.openqa.selenium.WebElement;

public class NavigationUtil {

    public static void acessarTelaCategorias(WebDriver driver) {
        //aguarda a ação dos seletores para depois executar
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.findElement(By.cssSelector("[data-testid='new-category-button']")).click();

        //pega a nova tela que se abriu, após clicar em new-category
        for (String aba : driver.getWindowHandles()){
            driver.switchTo().window(aba);
        }

        //clica no botão, após abertura da nova tela 
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("[data-testid='add-category-btn']")
        )).click();

    }


}

