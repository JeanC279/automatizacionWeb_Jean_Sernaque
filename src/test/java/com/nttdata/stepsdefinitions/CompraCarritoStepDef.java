package com.nttdata.stepsdefinitions;

import com.nttdata.steps.CompraCarritoSteps;
import io.cucumber.java.en.*;

public class CompraCarritoStepDef {

    CompraCarritoSteps compraSteps = new CompraCarritoSteps();

    @Given("estoy en la página de la tienda")
    public void estoyEnLaPaginaDeLaTienda() {
        compraSteps.openPage();
    }

    @And("me logueo con mi usuario {string} y clave {string}")
    public void meLogueoConMiUsuarioYClave(String usuario, String clave) {
        compraSteps.login(usuario, clave);
        compraSteps.validarAutenticacionExitosa();
    }

    @When("navego a la categoria {string} y subcategoria {string}")
    public void navegoALaCategoriaYSubcategoria(String categoria, String subcategoria) {
        compraSteps.navegarCategoriaYSubcategoria(categoria, subcategoria);
    }

    @And("agrego {int} unidades del primer producto al carrito")
    public void agregoUnidadesDelPrimerProductoAlCarrito(int cantidad) {
        compraSteps.agregarUnidadesDelPrimerProducto(cantidad);
    }

    @Then("valido en el popup la confirmación del producto agregado")
    public void validoEnElPopupLaConfirmacionDelProductoAgregado() {
        compraSteps.validarMensajeProductoAgregado();
    }

    @And("valido en el popup que el monto total sea calculado correctamente")
    public void validoEnElPopupQueElMontoTotalSeaCalculadoCorrectamente() {
        compraSteps.validarMontoTotalEnPopup();
    }

    @When("finalizo la compra")
    public void finalizoLaCompra() {
        compraSteps.finalizarCompra();
    }

    @Then("valido el titulo de la pagina del carrito")
    public void validoElTituloDeLaPaginaDelCarrito() {
        compraSteps.validarTituloPaginaCarrito();
    }

    @And("vuelvo a validar el calculo de precios en el carrito")
    public void vuelvoAValidarElCalculoDePreciosEnElCarrito() {
        compraSteps.validarCalculoPreciosEnCarrito();
    }
}