import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

public class ejercicio8 {

    private static Path capturarElemento(WebElement elemento, Path destino) throws IOException {
        File origen = elemento.getScreenshotAs(OutputType.FILE);
        Files.copy(origen.toPath(), destino, StandardCopyOption.REPLACE_EXISTING);
        return destino;
    }

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            driver.get("https://automationexercise.com/products");
            ((JavascriptExecutor) driver).executeScript("document.querySelectorAll('iframe, ins, .adsbygoogle').forEach(e => e.remove());");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".features_items .product-image-wrapper")));
            System.out.println("Listado de productos visible.");
            WebElement tarjeta = driver.findElement(By.cssSelector(".features_items .product-image-wrapper"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", tarjeta);
            wait.until(ExpectedConditions.visibilityOf(tarjeta));
            Path carpeta = Paths.get("capturas_componentes");
            Files.createDirectories(carpeta);

            Path rutaTarjeta = capturarElemento(tarjeta, carpeta.resolve("tarjeta_producto.png"));
            WebElement buscador = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", buscador);
            Path rutaCampo = capturarElemento(buscador, carpeta.resolve("campo_busqueda.png"));
            for (Path p : new Path[]{rutaTarjeta, rutaCampo}) {
                if (Files.exists(p)) {
                    System.out.println("OK: existe " + p.getFileName() + " -> " + p.toAbsolutePath());
                } else {
                    System.out.println("ERROR: no existe " + p.getFileName());
                }
            }
        } catch (Exception e) {
            System.out.println("Error de ejecución en Ejercicio 2: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
