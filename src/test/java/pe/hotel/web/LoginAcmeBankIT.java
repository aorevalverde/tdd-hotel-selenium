package pe.hotel.web;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.nio.file.Paths;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterAll;

class LoginAcmeBankIT {

    private static final By CAJA_USUARIO = By.id("username");
    private static final By CAJA_CLAVE = By.id("password");
    private static final By BOTON_INGRESAR = By.id("loginBtn");
    private static final By ZONA_MENSAJE = By.id("mensaje");

    private static WebDriver driver;
    private static String direccionPagina;

    @BeforeAll
    static void prepararNavegador() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        direccionPagina = Paths.get("src/test/resources/login_acmebank.html")
                .toAbsolutePath().toUri().toString();
    }

    @BeforeEach
    void abrirPagina() {
        driver.get(direccionPagina);
    }

    private void ingresar(String usuario, String clave) {
        driver.findElement(CAJA_USUARIO).clear();
        driver.findElement(CAJA_CLAVE).clear();
        if (!usuario.isEmpty()) driver.findElement(CAJA_USUARIO).sendKeys(usuario);
        if (!clave.isEmpty()) driver.findElement(CAJA_CLAVE).sendKeys(clave);
        driver.findElement(BOTON_INGRESAR).click();
    }

    private String textoMensaje() {
        return driver.findElement(ZONA_MENSAJE).getText();
    }

    @Test
    void configuracionCorrecta() {
        assertNotNull(driver.getTitle());
    }

    @Test
    void escenario1_loginExitoso() {
        ingresar("admin", "12345");
        assertEquals("Bienvenido, admin", textoMensaje());
    }

    @Test
    void escenario2_credencialesInvalidas() {
        ingresar("usuario_falso", "clave_falsa");
        assertEquals("Credenciales inválidas", textoMensaje());
    }

    @Test
    void escenario3_camposVacios() {
        ingresar("", "");
        assertEquals("Todos los campos son obligatorios", textoMensaje());
    }

    @AfterAll
    static void cerrarNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }
}