import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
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
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ejercicio6 {

    private static final Path CARPETA = Paths.get("evidencias");
    private static final String SELLO =
            LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

    private static Path capturar(WebDriver driver, String nombre) throws IOException {
        File origen = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String base = nombre.replace(".png", "");
        Path destino = CARPETA.resolve(base + "_" + SELLO + ".png");
        Files.copy(origen.toPath(), destino, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Captura guardada: " + destino.toAbsolutePath());
        return destino;
    }

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            Files.createDirectories(CARPETA);

            driver.manage().window().maximize();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            driver.get("https://www.demoblaze.com/");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#tbodyid .card-title a")));
            Path c1 = capturar(driver, "01_inicio.png");
            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Nokia lumia 1520"))).click();
            wait.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.cssSelector(".name"), "Nokia lumia 1520"));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Add to cart")));
            Path c2 = capturar(driver, "02_detalle_producto.png");

            driver.findElement(By.linkText("Add to cart")).click();
            Alert alerta = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Texto de la alerta: " + alerta.getText());
            alerta.accept();
            Path c3 = capturar(driver, "03_producto_agregado.png");
            boolean todos = Files.exists(c1) && Files.exists(c2) && Files.exists(c3);
            if (todos) {
                System.out.println("los tres archivos están en la carpeta evidencias");
            } else {
                System.out.println("falta al menos una captura");
            }
        } catch (Exception e) {
            System.out.println("Error de ejecución en Actividad 6: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
