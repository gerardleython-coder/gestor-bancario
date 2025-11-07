package com.banco.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaCarrito {
    public static final Target BOTON_VER_CARRITO = Target.the("boton ver carrito").locatedBy("#boton-ver-carrito");
    public static final Target LISTA_PRODUCTOS = Target.the("lista productos en carrito").locatedBy(".carrito-producto");
    public static final Target PRODUCTO_EN_CARRITO_POR_NOMBRE = Target.the("producto en carrito por nombre").locatedBy("//div[contains(@class,'carrito-producto') and .//h3[text()='{0}']]");
}
