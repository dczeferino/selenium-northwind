package app.vercel.northwind.tests.login.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtil {

    private static final int TEMPO_ESPERA = 5;

    public static void aguardarUrl(WebDriver driver, String url) {

        new WebDriverWait(driver, Duration.ofSeconds(TEMPO_ESPERA))
                .until(ExpectedConditions.urlContains(url));
    }

    public static WebElement aguardarElementoVisivel(
            WebDriver driver, By locator) {

        return new WebDriverWait(driver, Duration.ofSeconds(TEMPO_ESPERA))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static boolean aguardarElementoDesaparecer(
            WebDriver driver, By locator) {

        return new WebDriverWait(driver, Duration.ofSeconds(TEMPO_ESPERA))
                .until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }
}

