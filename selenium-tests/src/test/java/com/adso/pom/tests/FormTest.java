// Indica que esta clase pertenece al paquete de pruebas del proyecto.
package com.adso.pom.tests;

// Permite guardar los nombres de campos y sus estados true/false.
import java.io.File;
import java.util.Map;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.adso.pom.pages.FormPage;

import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * Documenta la clase que prepara el navegador y ejecuta la prueba del formulario.
 * La prueba consulta el estado de cada campo obligatorio y valida el resultado del envío.
 */
public class FormTest {

    // Guarda el navegador que Selenium controla durante la prueba.
    private WebDriver driver;
    // Guarda el objeto que agrupa las acciones y consultas de la página del formulario.
    private FormPage formPage;

    // JUnit ejecuta este método automáticamente antes de cada método de prueba.
    @BeforeEach
    public void setUp() {
        // Crea el objeto donde se definirán las opciones de inicio del navegador.
        ChromeOptions options = new ChromeOptions();

        // Si se ejecuta dentro del contenedor Linux (Jenkins/Docker), usa Chromium del sistema.
        File chromiumLinux = new File("/usr/bin/chromium");
        if (chromiumLinux.exists()) {
            options.setBinary("/usr/bin/chromium");
            System.setProperty("webdriver.chrome.driver", "/usr/bin/chromedriver");
        } else {
            WebDriverManager.chromedriver().setup();
        }

        // Banderas obligatorias para ejecución desatendida (Headless) en servidores CI.
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--remote-allow-origins=*");

        // Inicia Chrome utilizando las opciones que se configuraron arriba.
        driver = new ChromeDriver(options);
        // Navega al formulario de práctica de DemoQA.
        driver.get("https://demoqa.com/automation-practice-form");

        // Crea el Page Object y le entrega el navegador para que pueda usar Selenium.
        formPage = new FormPage(driver);
        // Quita anuncios y el pie de página que podrían cubrir partes del formulario.
        formPage.removerAnunciosYFooter();
    }

    // Le indica a JUnit que este método contiene una prueba automatizada.
    @Test
    // Nombre descriptivo que JUnit puede mostrar en los resultados de la prueba.
    @DisplayName("Los campos obligatorios deben estar completos para enviar el formulario")
    // Declara la prueba; InterruptedException permite usar Thread.sleep dentro del método.
    public void testValidacionFormulario() throws InterruptedException {
        // Imprime una línea separadora para que el resultado sea más fácil de leer.
        System.out.println("==========================================================");
        // Informa en la terminal el objetivo de la prueba que se está ejecutando.
        System.out.println("EJECUTANDO PRUEBA: Estado de campos obligatorios y envío");
        // Imprime otra línea separadora para encerrar el encabezado.
        System.out.println("==========================================================");

        formPage.ingresarNombreCompleto("Jhojan", "Silva");
        // Escribe el correo y el celular en sus respectivos campos.
        formPage.ingresarContacto("jhojan.silva@adso.edu.co", "3001234567");
        // Selecciona una opción de género para completar ese campo obligatorio.
        formPage.seleccionarGenero();
        // Escribe y selecciona la materia Maths.
        formPage.seleccionarMateria("Maths");
        // Escribe una dirección en el campo de dirección actual.
        formPage.ingresarDireccion("Calle 22 # 10-80, Funza");
        // Marca una opción de pasatiempo.
        formPage.seleccionarPasatiempo();

        // Consulta en FormPage si cada campo obligatorio es válido y guarda esos resultados.
        Map<String, Boolean> estadoCampos = formPage.obtenerEstadoCamposObligatorios();
        // Recorre las entradas del mapa; campo contiene el nombre y completo su valor true/false.
        estadoCampos.forEach((campo, completo) ->
                // Imprime cada campo y su estado booleano en la terminal.
                System.out.println(campo + ": " + completo));

        // Declara una cadena que almacenará los nombres de los campos incompletos.
        String camposFaltantes = estadoCampos.entrySet().stream()
                // Conserva solamente las entradas cuyo valor booleano es false.
                .filter(campo -> !campo.getValue())
                // Convierte cada entrada seleccionada en el nombre del campo.
                .map(Map.Entry::getKey)
                // Une los nombres encontrados con coma y espacio entre ellos.
                .reduce((primero, siguiente) -> primero + ", " + siguiente)
                // Si no había campos false, usa una cadena vacía como resultado.
                .orElse("");
        // Exige que no haya campos faltantes; si hay alguno, JUnit falla con su nombre en el mensaje.
        assertTrue(camposFaltantes.isEmpty(),
                // Este texto acompaña al fallo e indica qué campo o campos se deben completar.
                "ERROR: falta llenar un campo obligatorio: " + camposFaltantes);

        // Si la aserción anterior pasó, envía el formulario porque todos los campos están completos.
        formPage.enviarFormulario();
        // Espera 1,5 segundos para dar tiempo a que el sitio procese el envío y muestre su respuesta.
        Thread.sleep(1500);

        // Consulta si está visible el modal que confirma el envío exitoso.
        boolean modalExitoso = formPage.seMuestraModalConfirmacion();
        // Falla la prueba si el formulario completo no produjo el modal de confirmación.
        assertTrue(modalExitoso,
                // Explica el motivo del fallo si no se mostró el modal.
                "LA PRUEBA FALLÓ: El formulario debió registrarse exitosamente al tener todos los campos llenos.");

        // Lee el texto que aparece en el encabezado del modal de confirmación.
        String mensajeObtenido = formPage.obtenerMensajeConfirmacion();
        // Muestra en la terminal el texto de confirmación encontrado.
        System.out.println(">> Mensaje de confirmación: \"" + mensajeObtenido + "\"");
        // Compara el texto real con el mensaje esperado y falla si no coinciden.
        assertEquals("Thanks for submitting the form", mensajeObtenido,
                // Explica el fallo si el modal tiene un título diferente al esperado.
                "LA PRUEBA FALLÓ: El título del modal de confirmación no fue el esperado.");

        // Se imprime solamente si las validaciones anteriores no fallaron.
        System.out.println("PRUEBA PASÓ: Con todos los campos llenos, el formulario se envió exitosamente.");
        // Imprime una línea para cerrar visualmente el resultado en la terminal.
        System.out.println("==========================================================");
    }

    // JUnit ejecuta este método automáticamente al terminar cada prueba, incluso si falla.
    @AfterEach
    public void tearDown() {
        // Comprueba que Chrome alcanzó a iniciarse antes de intentar cerrarlo.
        if (driver != null) {
            // Informa en la terminal que se cerrará la sesión del navegador.
            System.out.println("Cerrando sesión de Chrome...");
            // Cierra Chrome y libera los recursos asociados a la sesión de Selenium.
            driver.quit();
        }
    }
}
