
package app.vercel.northwind.tests.login.category;

import app.vercel.northwind.tests.login.base.BaseTest;
import app.vercel.northwind.tests.login.utils.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.io.IOException;

public class CategoryTest extends BaseTest {


    @Test
    @DisplayName("Deve exibir erro ao tentar salvar categoria sem nome")
    public void testNomeObrigatorio() throws IOException {

        LoginUtil.realizarLogin(driver);
        NavigationUtil.acessarTelaCategorias(driver);

        CategoryUtil.preencherDescricao(
                driver, "Descrição válida com mais de 10 caracteres"
        );

        CategoryUtil.clicarSalvar(driver);

        WebElement erro = WaitUtil.aguardarElementoVisivel(
                driver,
                By.cssSelector("[data-testid='error-category-name']")
        );

        Assertions.assertTrue(erro.isDisplayed());
        Assertions.assertEquals(
                "Nome da categoria é obrigatório",
                erro.getText()
        );

        ScreenshotUtil.capturar(driver, "nome_obrigatorio");
    }

    @Test
    @DisplayName("Deve exibir erro ao tentar salvar categoria sem descrição")
    public void testDescricaoObrigatoria() throws IOException {

        LoginUtil.realizarLogin(driver);
        NavigationUtil.acessarTelaCategorias(driver);

        CategoryUtil.preencherNome(driver, "Categoria Teste");

        CategoryUtil.clicarSalvar(driver);

        WebElement erro = WaitUtil.aguardarElementoVisivel(
                driver,
                By.cssSelector("[data-testid='error-category-description']")
        );

        Assertions.assertTrue(erro.isDisplayed());
        Assertions.assertEquals(
                "Descrição é obrigatória",
                erro.getText()
        );

        ScreenshotUtil.capturar(driver, "descricao_obrigatoria");
    }

    @Test
    @DisplayName("Deve exibir erro ao informar nome com menos de 2 caracteres")
    public void testNomeInvalido() throws IOException {

        LoginUtil.realizarLogin(driver);
        NavigationUtil.acessarTelaCategorias(driver);

        CategoryUtil.preencherNome(driver, "A");

        CategoryUtil.preencherDescricao(
                driver, "Descrição válida com mais de 10 caracteres"
        );

        CategoryUtil.clicarSalvar(driver);

        WebElement erro = WaitUtil.aguardarElementoVisivel(
                driver,
                By.cssSelector("[data-testid='error-category-name']")
        );

        Assertions.assertTrue(erro.isDisplayed());
        Assertions.assertEquals(
                "Deve ter entre 2 e 50 caracteres",
                erro.getText()
        );

        ScreenshotUtil.capturar(driver, "nome_invalido");
    }


    @Test
    @DisplayName("Validar cadastro com descrição inferior a 10 caracteres")
    public void testDescricaoInvalida() throws IOException {

        LoginUtil.realizarLogin(driver);

        NavigationUtil.acessarTelaCategorias(driver);

        CategoryUtil.preencherNome(driver, "Categoria Teste");

        CategoryUtil.preencherDescricao(driver, "Curta");

        CategoryUtil.clicarSalvar(driver);

        WebElement erro = WaitUtil.aguardarElementoVisivel(
                driver,
                By.cssSelector("[data-testid='error-category-description']")
        );

        Assertions.assertAll(
                "Validação da descrição inválida",

                () -> Assertions.assertTrue(
                        erro.isDisplayed(),
                        "A mensagem de erro deveria estar visível"
                ),

                () -> Assertions.assertEquals(
                        "Deve ter entre 10 e 200 caracteres",
                        erro.getText().trim(),
                        "A mensagem apresentada está incorreta"
                )
        );

        ScreenshotUtil.capturar(driver, "descricao_inferior_a_10");
    }


    @Test
    @DisplayName("Deve cadastrar categoria com sucesso")
    public void testCadastroCategoriaComSucesso() throws IOException {

        LoginUtil.realizarLogin(driver);

        NavigationUtil.acessarTelaCategorias(driver);

        CategoryUtil.preencherNome(driver, "Categoria_" + System.currentTimeMillis());

        CategoryUtil.preencherDescricao(
                driver, "Descrição válida com mais de 10 caracteres"
        );

        CategoryUtil.clicarSalvar(driver);

        WebElement toast = WaitUtil.aguardarElementoVisivel(
                driver,
                By.xpath("//*[text()='Categoria cadastrada com sucesso!']")
        );

        Assertions.assertTrue(toast.isDisplayed());
        Assertions.assertEquals(
                "Categoria cadastrada com sucesso!",
                toast.getText()
        );

        ScreenshotUtil.capturar(driver, "cadastro_sucesso");
    }

}
