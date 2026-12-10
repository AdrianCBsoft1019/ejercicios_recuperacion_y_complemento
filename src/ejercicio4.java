import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ejercicio4 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            driver.get("https://demoqa.com/dynamic-properties");
            ((JavascriptExecutor) driver).executeScript(
                    "document.querySelectorAll('#fixedban, footer, iframe').forEach(e => e.remove());");
            String claseInicial = driver.findElement(By.id("colorChange")).getDomAttribute("class");
            System.out.println("Clase CSS inicial: " + claseInicial);

            WebElement botonEnable = driver.findElement(By.id("enableAfter"));
            if (!botonEnable.isEnabled()) {
                System.out.println("OK: el botón 'Will enable 5 seconds' inicia DESHABILITADO");
            } else {
                System.out.println("ERROR: el botón ya estaba habilitado");
            }
            wait.until(ExpectedConditions.elementToBeClickable(By.id("enableAfter"))).click();
            System.out.println("el botón se habilitó y se hizo clic");
            wait.until(d -> !claseInicial.equals(d.findElement(By.id("colorChange")).getDomAttribute("class")));
            String claseFinal = driver.findElement(By.id("colorChange")).getDomAttribute("class");
            System.out.println("la clase CSS cambió -> " + claseFinal);
            WebElement botonVisible = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("visibleAfter")));
            System.out.println("el botón 'Visible After 5 Seconds' ahora es visible");
            wait.until(ExpectedConditions.elementToBeClickable(botonVisible)).click();
            System.out.println("se validaron cambios de estado, estilo y visibilidad");
            wait.until(ExpectedConditions.elementToBeClickable(botonVisible)).click();

            System.out.println("se validaron cambios de estado, estilo y visibilidad");
        } finally {
            driver.quit();
        }
    }
}
