import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ejercicio10 {

    private static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private static void registrar(BufferedWriter log, String mensaje) throws IOException {
        String linea = "[" + LocalDateTime.now().format(FORMATO) + "] " + mensaje;
        log.write(linea);
        log.newLine();
        log.flush();
        System.out.println(linea);
    }

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            Path carpeta = Paths.get("registros");
            Files.createDirectories(carpeta);
            Path archivoLog = carpeta.resolve("prueba_busqueda.log");
            try (BufferedWriter log = Files.newBufferedWriter(archivoLog, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
                registrar(log, "INICIO de la prueba de búsqueda");
                driver.manage().window().maximize();
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
                driver.get("https://automationexercise.com/products");
                ((JavascriptExecutor) driver).executeScript("document.querySelectorAll('iframe, ins, .adsbygoogle').forEach(e => e.remove());");
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
                registrar(log, "Página de productos abierta");

                String termino = "jean";
                WebElement campo = driver.findElement(By.id("search_product"));
                campo.sendKeys(termino);
                registrar(log, "Término buscado: " + termino);
                driver.findElement(By.id("submit_search")).click();
                try {
                    WebElement encabezado = wait.until(ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//h2[contains(@class,'title') and contains(normalize-space(.),'Searched Products')]")));
                    registrar(log, "VALIDACIÓN OK: resultados encontrados (" + encabezado.getText() + ")");
                } catch (Exception e) {
                    registrar(log, "VALIDACIÓN FALLIDA: no apareció el encabezado de resultados");
                }
                registrar(log, "FIN de la prueba de búsqueda");
            }System.out.println("Archivo LOG: " + archivoLog.toAbsolutePath());
        } catch (Exception e) {
            System.out.println("Error de ejecución en Ejercicio 4: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
