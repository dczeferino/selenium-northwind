package app.vercel.northwind.tests.login;

import app.vercel.northwind.tests.base.BaseTest;
import app.vercel.northwind.tests.utils.ScreenshotUtil;
import app.vercel.northwind.tests.utils.TestData;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

//Nessa classe estou instanciando a classe BaseTest
public class LoginTest extends BaseTest {

    @Test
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
    public void testValidarCamposObrigatoriosVazios() throws Exception {

        //metodo utilizando WebElement

        //clica nos input da tela
        WebElement inputEmail = driver.findElement(By.name("email"));
        WebElement inputPassword = driver.findElement(By.name("password"));

        //clica no botão submit
        WebElement btnLogin = driver.findElement(By.xpath("//button[@type='submit']"));

        inputEmail.click();
        inputPassword.click();
        btnLogin.click();

        //Valida se a mensagem esta apresentando na tela
        Assertions.assertTrue(driver.findElement(By.cssSelector("[data-testid='password-error']")).isDisplayed(), "Email e senha são obrigatórios");

        //validar mensagem que apresenta da tela
        WebElement mensagem = driver.findElement(By.cssSelector("[data-testid='password-error']"));
        Assertions.assertTrue(mensagem.isDisplayed());
        Assertions.assertEquals("Email e senha são obrigatórios",  mensagem.getText());

        //vai evidenciar o teste e criar um arquivo com o no senha incorreta
        ScreenshotUtil.capturar(driver, "senha_incorreto");
    }

    @Test
    public void testValidarFormatoEmailInvalido() throws Exception {
        //utilizando o metodo WebElement
        //utilizando a classe utils para referente os inputs

        WebElement inputEmail = driver.findElement(By.name("email"));
        WebElement inputPassword = driver.findElement(By.name("password"));
        WebElement btnLogin = driver.findElement(By.xpath("//button[@type='submit']"));

        //aplicando a classe TestData do pacote utils na ação sendKeys
        inputEmail.sendKeys(TestData.EMAIL_INVALIDO);
        inputPassword.sendKeys(TestData.SENHA_VALIDA);
        btnLogin.click();

        //validar se a mensagem que apresenta da tela esta de acordo com a regra de negocio
        WebElement mensagem = driver.findElement(By.cssSelector("[data-testid='email-error']"));
        Assertions.assertTrue(mensagem.isDisplayed());
        //Assertions.assertEquals("Formato de email inválido. Use: nome@dominio.com", mensagem.getText());
        Assertions.assertEquals(TestData.MSG_EMAIL_INVALIDO, mensagem.getText());

        ScreenshotUtil.capturar(driver, "email_invalido");
    }

    @Test
    public void testValidarUsuarioNaoEncontrado() throws Exception {

        driver.findElement(By.name("email")).sendKeys("usuario@gmail.com");
        driver.findElement(By.name("password")).sendKeys("Senha123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        //validar se a mensagem que apresenta da tela esta de acordo com a regra de negocio
        WebElement mensagem = driver.findElement(By.cssSelector("[data-testid='email-error']"));
        Assertions.assertTrue(mensagem.isDisplayed());
        Assertions.assertEquals(TestData.MSG_USUARIO_NAO_ENCONTRADO, mensagem.getText());

        ScreenshotUtil.capturar(driver, "usuario_nao_encontrado");
    }

    //Este metodo serve para fechar os navegadores.
    public void tearDown(){
        //driver.quit();
    }
}

