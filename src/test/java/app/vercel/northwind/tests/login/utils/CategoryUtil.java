package app.vercel.northwind.tests.login.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CategoryUtil {

    public static void preencherNome(WebDriver driver, String nome) {

        driver.findElement(
                By.cssSelector("[name='name']")
        ).sendKeys(nome);
    }

    public static void preencherDescricao(WebDriver driver, String descricao) {

        driver.findElement(
                By.cssSelector("[data-testid='category-description-input']")
        ).sendKeys(descricao);


    }

    public static void clicarSalvar(WebDriver driver) {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );

        WebElement botaoSalvar = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("[data-testid='save-category-btn']")
                )
        );

        botaoSalvar.click();
    }


    public static WebElement obterMensagemErro(WebDriver driver, String campo) {

        return driver.findElement(
                By.cssSelector("[data-testid='error-category-" + campo + "']")
        );
    }

    public static WebElement obterMensagemSucesso(WebDriver driver) {

        return driver.findElement(
                By.xpath("//*[text()='Categoria cadastrada com sucesso!']")
        );
    }

    public static WebElement obterMensagemSemAutenticacao(WebDriver driver) {

        return driver.findElement(
                By.xpath("//*[text()='Você precisa estar logado']")
        );
    }


}

