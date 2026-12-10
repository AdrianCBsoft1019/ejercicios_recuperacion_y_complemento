import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ejercicio5 {
    private static final By BARRA = By.cssSelector("#progressBar .progress-bar");
    private static final By BOTON = By.id("startStopButton");
    private static final By RESET = By.id("resetButton");

    private static int porcentaje(WebDriver driver) {
        String valor = driver.findElement(BARRA).getDomAttribute("aria-valuenow");
        return Integer.parseInt(valor.trim());
    }

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            driver.get("https://demoqa.com/progress-bar");
            ((JavascriptExecutor) driver).executeScript(
                    "document.querySelectorAll('#fixedban, footer, iframe').forEach(e => e.remove());");
            int inicial = porcentaje(driver);
            System.out.println("Porcentaje inicial: " + inicial + "% -> " + (inicial == 0 ? "OK" : "ERROR"));
            wait.until(ExpectedConditions.elementToBeClickable(BOTON)).click();
            wait.until(d -> porcentaje(d) >= 40);

            driver.findElement(BOTON).click();
            int detenido = porcentaje(driver);
            System.out.println("Porcentaje al detener: " + detenido + "% -> " + (detenido >= 40 ? "OK" : "ERROR"));
            driver.findElement(BOTON).click();
            wait.until(d -> porcentaje(d) == 100);
            System.out.println("Porcentaje final: " + porcentaje(driver) + "% -> OK");

            wait.until(ExpectedConditions.visibilityOfElementLocated(RESET));
            System.out.println("el botón Reset apareció");
            driver.findElement(RESET).click();
            wait.until(d -> porcentaje(d) == 0);
            System.out.println("la barra volvió a " + porcentaje(driver) + "%");
            System.out.println("Validaciones de la barra de progreso completadas.");
        } finally {
            driver.quit();
        }
    }
}
