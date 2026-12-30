package app.vercel.northwind.tests.login.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


public class ScreenshotUtil {

    public static void capturar(WebDriver driver, String nomeArquivo){
        File origem = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        Path destino = Paths.get("evidencias/"+nomeArquivo+".png");
        destino.toFile().getParentFile().mkdirs();
        try {
            //Não permiti que o arquivo seja substituido.
            //Files.copy(origem.toPath(), destino);

            //permite que o arquivo seja substituido sem manter a copia anterior
            Files.copy(origem.toPath(), destino, java.nio.file.StandardCopyOption.REPLACE_EXISTING);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
