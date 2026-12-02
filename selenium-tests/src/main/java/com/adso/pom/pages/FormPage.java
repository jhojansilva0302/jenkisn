// Indica el paquete donde se encuentran las clases que representan páginas web.
package com.adso.pom.pages;

// Proporciona la unidad de tiempo usada para configurar las esperas de Selenium.
import java.time.Duration;
// Implementa un mapa que conserva el orden en que se agregan los campos.
import java.util.LinkedHashMap;
// Permite guardar la lista de elementos encontrados en la página.
import java.util.List;
// Define la interfaz para almacenar pares de nombre y valor booleano.
import java.util.Map;

// Permite localizar elementos HTML por id, CSS u otros criterios.
import org.openqa.selenium.By;
// Permite ejecutar JavaScript directamente sobre la página desde Selenium.
import org.openqa.selenium.JavascriptExecutor;
// Proporciona teclas especiales como ENTER.
import org.openqa.selenium.Keys;
// Interfaz principal para controlar el navegador.
import org.openqa.selenium.WebDriver;
// Representa un elemento HTML localizado en la página.
import org.openqa.selenium.WebElement;
// Proporciona condiciones listas para esperar elementos o estados de la página.
import org.openqa.selenium.support.ui.ExpectedConditions;
// Permite esperar hasta que una condición se cumpla o venza el tiempo límite.
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * PAGE CLASS: FormPage
 * Responsabilidad: Encapsular los localizadores DOM y las interacciones
 * de la vista del formulario web (https://demoqa.com/automation-practice-form).
 */
public class FormPage {

    // Guarda la sesión del navegador que esta clase utilizará para interactuar con la página.
    private WebDriver driver;
    // Centraliza las esperas explícitas para evitar buscar elementos antes de que estén disponibles.
    private WebDriverWait wait;

    // Localiza el campo First Name mediante el id definido en el HTML.
    private By txtNombre = By.id("firstName");
    // Localiza el campo Last Name mediante su id.
    private By txtApellido = By.id("lastName");
    // Localiza el campo de correo electrónico mediante su id.
    private By txtEmail = By.id("userEmail");
    // Localiza la etiqueta que permite seleccionar el radio de género masculino.
    private By radioGeneroMasculino = By.cssSelector("label[for='gender-radio-1']");
    // Localiza el campo para ingresar el número de celular.
    private By txtCelular = By.id("userNumber");
    // Localiza el campo de fecha de nacimiento.
    private By txtFechaNacimiento = By.id("dateOfBirthInput");
    // Localiza el campo que permite buscar y seleccionar una materia.
    private By txtMateria = By.id("subjectsInput");
    // Localiza la etiqueta de la primera casilla de pasatiempos.
    private By chkPasatiempo = By.cssSelector("label[for='hobbies-checkbox-1']");
    // Localiza el control para subir un archivo.
    private By fileSubirArchivo = By.id("uploadPicture");
    // Localiza el campo de dirección actual.
    private By txtDireccion = By.id("currentAddress");
    // Localiza el botón que envía el formulario.
    private By btnSubmit = By.id("submit");
    // Localiza el elemento HTML que contiene el formulario completo.
    private By formulario = By.id("userForm");
    // Localiza el título del modal que aparece tras enviar correctamente el formulario.
    private By modalConfirmacion = By.id("example-modal-sizes-title-lg");

    // Constructor: recibe el navegador que utilizará este Page Object.
    public FormPage(WebDriver driver) {
        // Conserva la referencia al navegador recibido desde la prueba.
        this.driver = driver;
        // Configura una espera explícita de hasta diez segundos para los elementos.
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Elimina anuncios y el pie de página que pueden obstruir las interacciones con el formulario.
    public void removerAnunciosYFooter() {
        try {
            // Ejecuta JavaScript que elimina el anuncio fijo y el footer si están presentes.
            ((JavascriptExecutor) driver).executeScript(
                "const ad = document.getElementById('fixedban'); if(ad) ad.remove();" +
                "const footer = document.querySelector('footer'); if(footer) footer.remove();"
            );
        } catch (Exception ignored) {
            // Si el sitio no permite esta limpieza, se continúa con la prueba.
        }
    }

    // Escribe el nombre y el apellido recibidos; una cadena vacía deja ese campo sin completar.
    public void ingresarNombreCompleto(String nombre, String apellido) {
        // Espera a que el campo del nombre exista en el DOM.
        WebElement inputNombre = wait.until(ExpectedConditions.presenceOfElementLocated(txtNombre));
        // Borra cualquier valor que ya estuviera en el campo.
        inputNombre.clear();
        // Escribe el nombre únicamente si no es null ni está vacío.
        if (nombre != null && !nombre.isEmpty()) {
            inputNombre.sendKeys(nombre);
        }

        // Busca el campo de apellido en la página actual.
        WebElement inputApellido = driver.findElement(txtApellido);
        // Borra cualquier valor anterior del campo de apellido.
        inputApellido.clear();
        // Escribe el apellido solo cuando se recibió un valor.
        if (apellido != null && !apellido.isEmpty()) {
            inputApellido.sendKeys(apellido);
        }
    }

    // Escribe el correo y el número celular en los campos de contacto.
    public void ingresarContacto(String email, String celular) {
        // Busca el campo de correo electrónico.
        WebElement inputEmail = driver.findElement(txtEmail);
        // Elimina cualquier correo que ya estuviera escrito.
        inputEmail.clear();
        // Escribe el correo si el argumento tiene contenido.
        if (email != null && !email.isEmpty()) {
            inputEmail.sendKeys(email);
        }

        // Busca el campo del número celular.
        WebElement inputCelular = driver.findElement(txtCelular);
        // Elimina cualquier número que ya estuviera escrito.
        inputCelular.clear();
        // Escribe el celular si el argumento tiene contenido.
        if (celular != null && !celular.isEmpty()) {
            inputCelular.sendKeys(celular);
        }
    }

    // Selecciona la opción de género masculino.
    public void seleccionarGenero() {
        // Espera hasta que la etiqueta de la opción pueda recibir una interacción.
        WebElement radio = wait.until(ExpectedConditions.elementToBeClickable(radioGeneroMasculino));
        // Activa la etiqueta mediante JavaScript para que se seleccione el radio asociado.
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", radio);
    }

    // Busca una materia y confirma la selección en la lista desplegable.
    public void seleccionarMateria(String materia) {
        // Solo intenta seleccionar la materia si se recibió un texto válido.
        if (materia != null && !materia.isEmpty()) {
            // Espera a que el campo de materias esté visible.
            WebElement inputMateria = wait.until(ExpectedConditions.visibilityOfElementLocated(txtMateria));
            // Escribe el texto para que aparezcan las opciones disponibles.
            inputMateria.sendKeys(materia);
            // Confirma la opción resaltada en la lista.
            inputMateria.sendKeys(Keys.ENTER);
        }
    }

    // Marca la primera opción disponible en la sección de pasatiempos.
    public void seleccionarPasatiempo() {
        // Espera hasta que la casilla de pasatiempo pueda seleccionarse.
        WebElement chk = wait.until(ExpectedConditions.elementToBeClickable(chkPasatiempo));
        // Hace clic en la etiqueta asociada a la casilla.
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", chk);
    }

    // Carga un archivo usando la ruta recibida como argumento.
    public void subirArchivo(String rutaArchivo) {
        // Espera a que el control de carga esté presente en el DOM.
        WebElement inputArchivo = wait.until(ExpectedConditions.presenceOfElementLocated(fileSubirArchivo));
        // Envía la ruta al control para que Selenium seleccione el archivo.
        inputArchivo.sendKeys(rutaArchivo);
    }

    // Escribe la dirección actual en su campo.
    public void ingresarDireccion(String direccion) {
        // Espera a que el campo de dirección sea visible.
        WebElement campoDireccion = wait.until(ExpectedConditions.visibilityOfElementLocated(txtDireccion));
        // Borra una dirección previa.
        campoDireccion.clear();
        // Escribe la dirección solo si se recibió un valor no vacío.
        if (direccion != null && !direccion.isEmpty()) {
            campoDireccion.sendKeys(direccion);
        }
    }

    // Envía el formulario haciendo clic en su botón de envío.
    public void enviarFormulario() {
        // Retira elementos que pudieran tapar el botón.
        removerAnunciosYFooter();
        // Espera a que el botón de envío exista en el DOM.
        WebElement boton = wait.until(ExpectedConditions.presenceOfElementLocated(btnSubmit));
        // Desplaza la página hasta el botón para dejarlo en pantalla.
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", boton);
        // Hace clic en el botón mediante JavaScript.
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", boton);
    }

    // Devuelve true cuando el campo de nombre está vacío o no supera su validación HTML.

    /**
     * Valida si el campo First Name está marcado como inválido por falta de dato obligatorio.
     */
    public boolean esCampoNombreInvalido() {
        // Espera hasta que el campo de nombre esté presente.
        WebElement inputNombre = wait.until(ExpectedConditions.presenceOfElementLocated(txtNombre));
        // Obtiene acceso a las funciones de JavaScript del navegador.
        JavascriptExecutor js = (JavascriptExecutor) driver;
        // Consulta si la validación HTML indica que falta un valor obligatorio.
        Boolean isValueMissing = (Boolean) js.executeScript("return arguments[0].validity.valueMissing;", inputNombre);
        // Consulta si el valor actual del campo cumple todas sus reglas HTML.
        Boolean isValid = (Boolean) js.executeScript("return arguments[0].checkValidity();", inputNombre);
        // Retorna true si falta el valor o si el campo no es válido.
        return Boolean.TRUE.equals(isValueMissing) || Boolean.FALSE.equals(isValid);
    }

    // Devuelve true cuando el nombre, apellido o celular no supera la validación HTML.
    /**
     * Valida si existe algún campo obligatorio sin llenar en el formulario.
     */
    public boolean tieneErroresCamposObligatorios() {
        // Espera a que el campo de nombre esté presente.
        WebElement inputNombre = wait.until(ExpectedConditions.presenceOfElementLocated(txtNombre));
        // Busca el campo de apellido.
        WebElement inputApellido = driver.findElement(txtApellido);
        // Busca el campo de número celular.
        WebElement inputCelular = driver.findElement(txtCelular);
        // Prepara la ejecución de validaciones HTML en el navegador.
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Guarda true si el nombre cumple sus reglas HTML y false si no.
        Boolean nombreValido = (Boolean) js.executeScript("return arguments[0].checkValidity();", inputNombre);
        // Guarda true si el apellido cumple sus reglas HTML y false si no.
        Boolean apellidoValido = (Boolean) js.executeScript("return arguments[0].checkValidity();", inputApellido);
        // Guarda true si el celular cumple sus reglas HTML y false si no.
        Boolean celularValido = (Boolean) js.executeScript("return arguments[0].checkValidity();", inputCelular);

        // Retorna true si al menos uno de los tres campos no es válido.
        return Boolean.FALSE.equals(nombreValido) || Boolean.FALSE.equals(apellidoValido) || Boolean.FALSE.equals(celularValido);
    }

    /**
     * Devuelve el estado de validez de cada campo obligatorio del formulario.
     * Cada valor es true si el campo cumple su validación y false si falta o no es válido.
     */
    public Map<String, Boolean> obtenerEstadoCamposObligatorios() {
        // LinkedHashMap conserva el orden de inserción para mostrar los campos en ese mismo orden.
        Map<String, Boolean> estadoFCampos = new LinkedHashMap<>();
        // Permite consultar con JavaScript las reglas HTML de validez de cada campo.
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Busca los campos de texto que el formulario considera obligatorios.
        WebElement inputNombre = wait.until(ExpectedConditions.presenceOfElementLocated(txtNombre));
        // Busca el campo del apellido para revisar su validez.
        WebElement inputApellido = driver.findElement(txtApellido);
        // Busca el campo del celular para revisar su validez.
        WebElement inputCelular = driver.findElement(txtCelular);

        // checkValidity consulta la validación HTML; para género se verifica que haya una opción marcada.
        // Almacena si el nombre cumple las restricciones HTML.
        estadoCampos.put("First Name", (Boolean) js.executeScript(
                "return arguments[0].checkValidity();", inputNombre));
        // Almacena si el apellido cumple las restricciones HTML.
        estadoCampos.put("Last Name", (Boolean) js.executeScript(
                "return arguments[0].checkValidity();", inputApellido));
        // Almacena true si hay un radio de género seleccionado; de lo contrario, guarda false.
        estadoCampos.put("Gender", !driver.findElements(By.cssSelector("input[name='gender']:checked")).isEmpty());
        // Almacena si el celular cumple las restricciones HTML.
        estadoCampos.put("Mobile Number", (Boolean) js.executeScript(
                "return arguments[0].checkValidity();", inputCelular));

        // Devuelve el mapa con los nombres de los campos y sus estados booleanos.
        return estadoCampos;
    }

    /**
     * Retorna el detalle descriptivo de los campos obligatorios que faltan por diligenciar.
     */
    public String obtenerMensajeErrorCamposFaltantes() {
        // Acumula los nombres de los campos obligatorios que estén vacíos.
        StringBuilder errores = new StringBuilder();
        // Permite consultar la propiedad valueMissing de los elementos HTML.
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Comprueba si el nombre no tiene un valor obligatorio.
        Boolean nombreFalta = (Boolean) js.executeScript("return arguments[0].validity.valueMissing;", driver.findElement(txtNombre));
        // Comprueba si el apellido no tiene un valor obligatorio.
        Boolean apellidoFalta = (Boolean) js.executeScript("return arguments[0].validity.valueMissing;", driver.findElement(txtApellido));
        // Comprueba si el celular no tiene un valor obligatorio.
        Boolean celularFalta = (Boolean) js.executeScript("return arguments[0].validity.valueMissing;", driver.findElement(txtCelular));

        // Agrega el nombre del campo si el navegador confirma que está vacío.
        if (Boolean.TRUE.equals(nombreFalta)) {
            errores.append("[First Name] ");
        }
        // Agrega el apellido si el navegador confirma que está vacío.
        if (Boolean.TRUE.equals(apellidoFalta)) {
            errores.append("[Last Name] ");
        }
        // Agrega el celular si el navegador confirma que está vacío.
        if (Boolean.TRUE.equals(celularFalta)) {
            errores.append("[Mobile Number] ");
        }

        // Devuelve los faltantes o un mensaje que indica que todos estos campos tienen valor.
        return errores.length() > 0 ? "Error por falta de llenar campo obligatorio: " + errores.toString().trim() : "Todos los campos obligatorios están llenos";
    }

    /**
     * Verifica si el formulario activó el estado de validación Bootstrap ('was-validated').
     */
    public boolean esFormularioMarcadoComoValidado() {
        // Espera a que el formulario esté presente en la página.
        WebElement form = wait.until(ExpectedConditions.presenceOfElementLocated(formulario));
        // Lee el atributo class del elemento form.
        String classAttribute = form.getAttribute("class");
        // Retorna true si la clase contiene el indicador was-validated.
        return classAttribute != null && classAttribute.contains("was-validated");
    }

    /**
     * Verifica si se desplegó el modal de confirmación exitoso.
     */
    public boolean seMuestraModalConfirmacion() {
        // Busca todos los elementos que coinciden con el localizador del modal.
        List<WebElement> modales = driver.findElements(modalConfirmacion);
        // Confirma que se encontró al menos uno y que el primero está visible.
        return !modales.isEmpty() && modales.get(0).isDisplayed();
    }

    /**
     * Obtiene el mensaje del modal de confirmación.
     */
    public String obtenerMensajeConfirmacion() {
        // Espera a que el título del modal de confirmación sea visible.
        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(modalConfirmacion));
        // Devuelve el texto visible del modal para que la prueba pueda compararlo.
        return modal.getText();
    }
}
