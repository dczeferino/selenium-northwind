package app.vercel.northwind.tests.login.category;

import app.vercel.northwind.tests.login.base.BaseTest;
import app.vercel.northwind.tests.login.utils.*;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class CategoryStepDefinitions extends BaseTest {

    @Before
    public void iniciarNavegador() {
        setUp();
    }

    @After
    public void encerrarNavegador() {
        tearDown();
    }

    @Dado("que o usuário está autenticado no sistema")
    public void auteicarUsuario() {
        LoginUtil.realizarLogin(driver);
    }

    @Quando("acessa a tela de categorias")
    public void acessarTelaDeCategorias() {
        NavigationUtil.acessarTelaCategorias(driver);
        ScreenshotUtil.capturar(driver, "Acesso a tela de categorias");
    }

    @Quando("preenche a descrição com {string}")
    public void preencherDescricao(String descricao) {
        CategoryUtil.preencherDescricao(driver, descricao);
        ScreenshotUtil.capturar(driver, "Campos preenchidos");
    }

    @Quando("preenche o nome da categoria com {string}")
    public void preencherNome(String nome) {
        CategoryUtil.preencherNome(driver, nome);
    }

    @Quando("preenche o nome da categoria com um nome único")
    public void preencherNomeUnico() {
        CategoryUtil.preencherNome(driver, "Categoria_" + System.currentTimeMillis());
    }

    @Quando("clica em salvar categoria")
    public void clicarEmSalvar() {
        CategoryUtil.clicarSalvar(driver);
    }

    @Entao("o sistema deve exibir o erro de nome {string}")
    public void validarErroDeNome(String mensagemEsperada) {
        validarMensagemErro("name", mensagemEsperada);
        ScreenshotUtil.capturar(driver, mensagemEsperada);
    }

    @Entao("o sistema deve exibir o erro de descrição {string}")
    public void validarErroDeDescricao(String mensagemEsperada) {
        validarMensagemErro("description", mensagemEsperada);
        ScreenshotUtil.capturar(driver, mensagemEsperada);
    }

    @Entao("o sistema deve exibir a mensagem de confirmação {string}")
    public void validarMensagemDeConfirmacao(String mensagemEsperada) {
        WebElement mensagem = WaitUtil.aguardarElementoVisivel(
                driver,
                By.xpath("//*[text()='" + mensagemEsperada + "']")
        );
        Assertions.assertEquals(mensagemEsperada, mensagem.getText());

        ScreenshotUtil.capturar(driver, mensagemEsperada);
    }


    private void validarMensagemErro(String campo, String mensagemEsperada) {
        WebElement mensagem = WaitUtil.aguardarElementoVisivel(
                driver,
                By.cssSelector("[data-testid='error-category-" + campo + "']")
        );
        Assertions.assertEquals(mensagemEsperada, mensagem.getText().trim());
    }
}
