package app.vercel.northwind.tests.login.login;

import app.vercel.northwind.tests.login.base.BaseTest;
import app.vercel.northwind.tests.login.utils.ScreenshotUtil;
import app.vercel.northwind.tests.login.utils.TestData;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

//Nessa classe estou instanciando a classe BaseTest
public class LoginTest extends BaseTest {

    @Test
    @DisplayName("Deve logar no sistema e apresentar pagina inicial")
    public void testLoginComSucesso(){

        WebElement inputEmail = driver.findElement(By.name("email"));
        WebElement inputPassword = driver.findElement(By.name("password"));
        //clica no botão submit
        WebElement btnLogin = driver.findElement(By.xpath("//button[@type='submit']"));

        inputEmail.sendKeys(TestData.EMAIL_VALIDO);
        inputPassword.sendKeys(TestData.SENHA_VALIDA);
        btnLogin.click();

        //Apos o click, devo acessar a pagina inicial do site em um medio tempo de 5 segundos
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.urlToBe("https://northwind-test-platform.vercel.app/products"));
        Assertions.assertEquals("https://northwind-test-platform.vercel.app/products", driver.getCurrentUrl());
    }

    @Test
    @DisplayName("Deve exibir informação que os campos devem estar preenchidos")
    public void testValidarCamposObrigatoriosVazios() throws Exception {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        //metodo utilizando WebElement

        //clica nos input da tela
        WebElement inputEmail = driver.findElement(By.name("email"));
        WebElement inputPassword = driver.findElement(By.name("password"));

        //clica no botão submit
        WebElement btnLogin = driver.findElement(By.xpath("//button[@type='submit']"));

        inputEmail.click();
        inputPassword.click();
        btnLogin.click();
                         
        //validar mensagem que apresenta da tela
        WebElement mensagem = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.cssSelector("[data-testid='password-error']")
                )
        );

                Assertions.assertTrue(mensagem.isDisplayed());
        Assertions.assertEquals("Email e senha são obrigatórios",  mensagem.getText());

        //vai evidenciar o teste e criar um arquivo com o no senha incorreta
        ScreenshotUtil.capturar(driver, "senha_incorreto");
    }

    @Test
    @DisplayName("Deve exibir erro ao informar email em formato invalido")
    public void testValidarFormatoEmailInvalido() throws Exception {
        //utilizando o metodo WebElement
        //utilizando a classe utils para referente os inputs

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Aguardar os campos estarem visíveis
        WebElement inputEmail = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("email"))
        );

        WebElement inputPassword = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("password"))
        );

        // Preencher os campos utilizando a classe TestData
        inputEmail.sendKeys(TestData.EMAIL_INVALIDO);
        inputPassword.sendKeys(TestData.SENHA_VALIDA);

        // Aguardar o botão estar disponível para clique
        WebElement btnLogin = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[@type='submit']")
                )
        );

        btnLogin.click();

        // Aguardar a mensagem de erro estar visível
        WebElement mensagem = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("[data-testid='email-error']")
                )
        );

        // Validar mensagem conforme regra de negócio
        Assertions.assertTrue(mensagem.isDisplayed());

        Assertions.assertEquals(
                TestData.MSG_EMAIL_INVALIDO,
                mensagem.getText()
        );

        // Capturar evidência do teste
        ScreenshotUtil.capturar(driver, "email_invalido");
    }

    @Test
    @DisplayName("Deve exibir erro ao não encontrar email na base de dados")
    public void testValidarUsuarioNaoEncontrado() throws Exception {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Localizar os campos e aguardar que estejam visíveis
        WebElement inputEmail = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("email"))
        );

        WebElement inputPassword = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("password"))
        );

        // Preencher os campos
        inputEmail.sendKeys("usuario@gmail.com");
        inputPassword.sendKeys("Senha123");

        // Aguardar que o botão esteja clicável
        WebElement btnLogin = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']"))
        );

        btnLogin.click();

        // Aguardar que a mensagem de erro esteja visível
        WebElement mensagem = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("[data-testid='email-error']")
                )
        );

        // Validar mensagem conforme regra de negócio
        Assertions.assertTrue(mensagem.isDisplayed());

        Assertions.assertEquals(
                TestData.MSG_USUARIO_NAO_ENCONTRADO,
                mensagem.getText()
        );

        // Capturar evidência
        ScreenshotUtil.capturar(driver, "usuario_nao_encontrado");
    }
}
