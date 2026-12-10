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

public class ejercicio7 {

    private static Path guardar(WebDriver driver, Path carpeta, String nombre) throws IOException {
        File origen = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Path destino = carpeta.resolve(nombre);
        Files.copy(origen.toPath(), destino, StandardCopyOption.REPLACE_EXISTING);
        return destino;
    }

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            Path carpeta = Paths.get("evidencias_consulta");
            Files.createDirectories(carpeta);
            System.out.println("Carpeta lista: " + carpeta.toAbsolutePath());

            driver.get("https://www.demoblaze.com/");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#tbodyid .card-title a")));
            Path c1 = guardar(driver, carpeta, "01_catalogo.png");
            System.out.println("Captura 1 guardada.");
            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Phones"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Nokia lumia 1520"))).click();
            wait.until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector("h2.name"), "Nokia lumia 1520"));
            System.out.println("Detalle cargado: " + driver.findElement(By.cssSelector("h2.name")).getText());

            Path c2 = guardar(driver, carpeta, "02_detalle.png");
            System.out.println("Captura 2 guardada.");
            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Add to cart"))).click();
            Alert alerta = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Alerta: " + alerta.getText());
            alerta.accept();
            wait.until(ExpectedConditions.elementToBeClickable(By.id("cartur"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//tbody[@id='tbodyid']//td[text()='Nokia lumia 1520']")));
            System.out.println("Confirmado: el producto aparece en el carrito.");
            Path c3 = guardar(driver, carpeta, "03_carrito.png");

            System.out.println("Ruta 1: " + c1.toAbsolutePath());
            System.out.println("Ruta 2: " + c2.toAbsolutePath());
            System.out.println("Ruta 3: " + c3.toAbsolutePath());
        } catch (Exception e) {
            System.out.println("Error de ejecución en Ejercicio 1: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
