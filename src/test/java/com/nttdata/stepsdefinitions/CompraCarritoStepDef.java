package com.nttdata.stepsdefinitions;

import com.nttdata.steps.CompraCarritoSteps;
import io.cucumber.java.en.*;

public class CompraCarritoStepDef {

    CompraCarritoSteps compraSteps = new CompraCarritoSteps();

    @Given("el usuario ingresa a la pagina de la tienda")
    public void elUsuarioIngresaALaPaginaDeLaTienda() {
        compraSteps.openPage();
    }

    @When("hace clic en iniciar sesion")
    public void haceClicEnIniciarSesion() {
        compraSteps.clickIniciarSesion();
    }

    @And("inicia sesion con usuario {string} y clave {string}")
    public void iniciaSesionConUsuarioYClave(String usuario, String clave) {
        compraSteps.login(usuario, clave);
    }

    @Then("se valida que la autenticacion fue exitosa")
    public void seValidaQueLaAutenticacionFueExitosa() {
        compraSteps.validarAutenticacionExitosa();
    }

    @When("el usuario ingresa a la categoria {string}")
    public void elUsuarioIngresaALaCategoria(String categoria) {
        compraSteps.ingresarCategoria(categoria);
    }

    @And("el usuario ingresa a la subcategoria {string}")
    public void elUsuarioIngresaALaSubcategoria(String subcategoria) {
        compraSteps.ingresarSubcategoria(subcategoria);
    }

    @And("agrega el producto {string} al carrito")
    public void agregaElProductoAlCarrito(String producto) {
        compraSteps.agregarProductoAlCarrito(producto);
    }

    @Then("se valida que el producto fue agregado correctamente")
    public void seValidaQueElProductoFueAgregadoCorrectamente() {
        compraSteps.validarMensajeProductoAgregado();
    }

    @When("el usuario entra al carrito de compras")
    public void elUsuarioEntraAlCarritoDeCompras() {
        compraSteps.entrarAlCarrito();
    }

    @Then("se valida el nombre del producto {string}")
    public void seValidaElNombreDelProducto(String producto) {
        compraSteps.validarNombreProductoEnCarrito(producto);
    }

    @And("se valida la cantidad del producto sea {string}")
    public void seValidaLaCantidadDelProductoSea(String cantidad) {
        compraSteps.validarCantidadProducto(cantidad);
    }

    @And("se valida que el precio del producto sea {string}")
    public void seValidaQueElPrecioDelProductoSea(String precio) {
        compraSteps.validarPrecioProducto(precio);
    }
}