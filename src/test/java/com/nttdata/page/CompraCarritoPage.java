package com.nttdata.page;

import org.openqa.selenium.By;

public class CompraCarritoPage {

    // LOGIN
    public By btnIniciarSesion = By.xpath("//a[contains(@href,'iniciar-sesion') and contains(normalize-space(.),'Iniciar sesión')]");
    public By txtCorreo = By.id("field-email");
    public By txtClave = By.id("field-password");
    public By btnSubmitLogin = By.id("submit-login");

    // AUTENTICACION
    public By linkCuentaUsuario = By.xpath("//a[contains(@class,'account')]");
    public By linkCerrarSesion = By.xpath("//a[contains(@href,'logout') or contains(normalize-space(.),'Cerrar sesión')]");

    // CATEGORIA
    public By categoriaAccesorios = By.xpath("(//a[contains(@href,'/6-accessories') and contains(normalize-space(.),'Accesorios')])[1]");

    // SUBCATEGORIA
    public By subcategoriaHomeAccessories = By.xpath("//div[@id='subcategories']//h5/a[contains(@href,'/8-home-accessories') and contains(normalize-space(.),'Home Accessories')]");

    // TITULO PAGINA
    public By tituloCategoria = By.xpath("//h1");

    // PRODUCTO EN HOME ACCESSORIES
    public By productoMugBest = By.xpath("//*[@id='js-product-list']/div[1]/div[1]/article/div/div[2]/h2/a");

    // DETALLE DEL PRODUCTO
    public By tituloDetalleProducto = By.xpath("//h1");
    public By btnAgregarAlCarritoDetalle = By.xpath("//*[@id='add-to-cart-or-refresh']/div[2]/div/div[2]/button");

    // MODAL PRODUCTO AGREGADO
    public By modalProductoAgregado = By.xpath("//div[@id='blockcart-modal']");
    public By lblModalProductoAgregado = By.xpath("//div[@id='blockcart-modal']//h4");
    public By btnIrAlCarritoDesdeModal = By.xpath("//div[@id='blockcart-modal']//a[contains(@href,'cart') or contains(@href,'carrito')]");

    // CARRITO
    public By lblProductoCarrito = By.xpath("//div[contains(@class,'product-line-info')]//a");
    public By txtCantidadCarrito = By.xpath("//input[contains(@class,'js-cart-line-product-quantity')]");
    public By lblPrecioCarrito = By.xpath("(//div[contains(@class,'product-line-grid-right')]//span[contains(@class,'price')])[1]");
}