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

public class ejercicio9 {
    private static Path guardar(WebDriver driver, Path destino) throws IOException {
        File origen = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Files.copy(origen.toPath(), destino, StandardCopyOption.REPLACE_EXISTING);
        return destino;
    }

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            driver.get("https://www.demoblaze.com/");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#tbodyid .card-title a")));
            Path carpeta = Paths.get("evidencias_fecha");
            Files.createDirectories(carpeta);
            String fechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            System.out.println("Fecha y hora de la ejecución: " + fechaHora);
            Path inicio = guardar(driver, carpeta.resolve("inicio_" + fechaHora + ".png"));

            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Nokia lumia 1520"))).click();
            wait.until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector("h2.name"), "Nokia lumia 1520"));
            Path detalle = guardar(driver, carpeta.resolve("detalle_" + fechaHora + ".png"));
            System.out.println("Archivo 1: " + inicio.getFileName());
            System.out.println("Archivo 2: " + detalle.getFileName());
            System.out.println("Ubicación: " + carpeta.toAbsolutePath());
        } catch (Exception e) {
            System.out.println("Error de ejecución en Ejercicio 3: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
