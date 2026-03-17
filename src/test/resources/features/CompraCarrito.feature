Feature: Flujo de compra en la tienda QALAB

  @compraCarrito
  Scenario: Iniciar sesion, navegar por categoria y agregar producto al carrito
    Given el usuario ingresa a la pagina de la tienda
    When hace clic en iniciar sesion
    And inicia sesion con usuario "jean@qalab.com" y clave "jeanqlab123"
    Then se valida que la autenticacion fue exitosa

    When el usuario ingresa a la categoria "Accesorios"
    And el usuario ingresa a la subcategoria "Home Accessories"
    And agrega el producto "Mug The best is yet to come" al carrito
    Then se valida que el producto fue agregado correctamente

    When el usuario entra al carrito de compras
    Then se valida el nombre del producto "Mug The best is yet to come"
    And se valida la cantidad del producto sea "1"
    And se valida que el precio del producto sea "S/ 11.90"