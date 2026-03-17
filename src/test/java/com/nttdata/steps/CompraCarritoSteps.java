package com.nttdata.steps;

import com.nttdata.core.DriverManager;
import com.nttdata.page.CompraCarritoPage;
import org.junit.Assert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CompraCarritoSteps {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final CompraCarritoPage page;

    public CompraCarritoSteps() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.page = new CompraCarritoPage();
    }

    public void openPage() {
        driver.get("https://qalab.bensg.com/store/pe/");
        driver.manage().window().maximize();
    }

    public void clickIniciarSesion() {
        WebElement btnLogin = wait.until(
                ExpectedConditions.elementToBeClickable(page.btnIniciarSesion)
        );
        clickConJs(btnLogin);
    }

    public void login(String usuario, String clave) {
        WebElement correo = wait.until(
                ExpectedConditions.visibilityOfElementLocated(page.txtCorreo)
        );
        correo.clear();
        correo.sendKeys(usuario);

        WebElement password = wait.until(
                ExpectedConditions.visibilityOfElementLocated(page.txtClave)
        );
        password.clear();
        password.sendKeys(clave);

        WebElement btnSubmit = wait.until(
                ExpectedConditions.elementToBeClickable(page.btnSubmitLogin)
        );
        clickConJs(btnSubmit);
    }

    public void validarAutenticacionExitosa() {
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(page.linkCuentaUsuario),
                ExpectedConditions.visibilityOfElementLocated(page.linkCerrarSesion)
        ));

        boolean cuentaVisible = !driver.findElements(page.linkCuentaUsuario).isEmpty();
        boolean logoutVisible = !driver.findElements(page.linkCerrarSesion).isEmpty();

        Assert.assertTrue("No se validó la autenticación", cuentaVisible || logoutVisible);
    }

    public void ingresarCategoria(String categoria) {
        if (!categoria.equalsIgnoreCase("Accesorios")) {
            Assert.fail("Categoría no implementada: " + categoria);
        }

        WebElement cat = wait.until(
                ExpectedConditions.visibilityOfElementLocated(page.categoriaAccesorios)
        );

        scrollAlElemento(cat);
        clickConJs(cat);

        wait.until(ExpectedConditions.urlContains("6-accessories"));

        String titulo = wait.until(
                ExpectedConditions.visibilityOfElementLocated(page.tituloCategoria)
        ).getText().trim();

        Assert.assertTrue(
                "No se abrió la categoría Accesorios",
                titulo.equalsIgnoreCase("Accesorios")
        );
    }

    public void ingresarSubcategoria(String subcategoria) {
        if (!subcategoria.equalsIgnoreCase("Home Accessories")) {
            Assert.fail("Subcategoría no implementada: " + subcategoria);
        }

        WebElement subcat = wait.until(
                ExpectedConditions.visibilityOfElementLocated(page.subcategoriaHomeAccessories)
        );

        scrollAlElemento(subcat);
        clickConJs(subcat);

        wait.until(ExpectedConditions.urlContains("8-home-accessories"));

        String titulo = wait.until(
                ExpectedConditions.visibilityOfElementLocated(page.tituloCategoria)
        ).getText().trim();

        Assert.assertTrue(
                "No se abrió la subcategoría Home Accessories",
                titulo.equalsIgnoreCase("Home Accessories")
        );
    }

    public void agregarProductoAlCarrito(String producto) {
        WebElement linkProducto = wait.until(
                ExpectedConditions.visibilityOfElementLocated(page.productoMugBest)
        );

        String nombreActual = normalizarTexto(linkProducto.getText()).toLowerCase();
        String nombreEsperado = normalizarTexto(producto).toLowerCase();

        Assert.assertEquals("No se encontró el producto esperado", nombreEsperado, nombreActual);

        scrollAlElemento(linkProducto);
        clickConJs(linkProducto);

        String tituloDetalle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(page.tituloDetalleProducto)
        ).getText();

        Assert.assertEquals(
                "No se abrió el detalle correcto del producto",
                nombreEsperado,
                normalizarTexto(tituloDetalle).toLowerCase()
        );

        WebElement btnAgregar = wait.until(
                ExpectedConditions.elementToBeClickable(page.btnAgregarAlCarritoDetalle)
        );

        scrollAlElemento(btnAgregar);
        clickConJs(btnAgregar);
    }

    public void validarMensajeProductoAgregado() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(page.modalProductoAgregado));

        String textoModal = wait.until(
                ExpectedConditions.visibilityOfElementLocated(page.lblModalProductoAgregado)
        ).getText().trim();

        Assert.assertTrue(
                "No se mostró el mensaje de producto agregado",
                textoModal.contains("Producto añadido") ||
                        textoModal.contains("Product successfully added")
        );
    }

    public void entrarAlCarrito() {
        WebElement btnCarrito = wait.until(
                ExpectedConditions.visibilityOfElementLocated(page.btnIrAlCarritoDesdeModal)
        );

        scrollAlElemento(btnCarrito);
        clickConJs(btnCarrito);
    }

    public void validarNombreProductoEnCarrito(String producto) {
        String nombreActual = wait.until(
                ExpectedConditions.visibilityOfElementLocated(page.lblProductoCarrito)
        ).getText();

        Assert.assertEquals(
                "El nombre del producto no coincide en el carrito",
                normalizarTexto(producto).toLowerCase(),
                normalizarTexto(nombreActual).toLowerCase()
        );
    }

    public void validarCantidadProducto(String cantidad) {
        String cantidadActual = wait.until(
                ExpectedConditions.visibilityOfElementLocated(page.txtCantidadCarrito)
        ).getAttribute("value").trim();

        Assert.assertEquals("La cantidad no coincide en el carrito", cantidad, cantidadActual);
    }

    public void validarPrecioProducto(String precioEsperado) {
        String precioActual = wait.until(
                ExpectedConditions.visibilityOfElementLocated(page.lblPrecioCarrito)
        ).getText();

        Assert.assertEquals(
                "El precio no coincide en el carrito",
                normalizarTexto(precioEsperado),
                normalizarTexto(precioActual)
        );
    }

    private void scrollAlElemento(WebElement elemento) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                elemento
        );
    }

    private void clickConJs(WebElement elemento) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", elemento);
    }

    private String normalizarTexto(String texto) {
        return texto
                .replace('\u00A0', ' ')
                .replaceAll("\\s+", " ")
                .trim();
    }
}