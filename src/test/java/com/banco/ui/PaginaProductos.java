package com.banco.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaProductos {
    public static final Target CAMPO_BUSCAR = Target.the("campo buscar producto").locatedBy("#campo-buscar-producto");
    public static final Target BOTON_BUSCAR = Target.the("boton buscar").locatedBy("#boton-buscar");
    // Botón agregado relativo al producto encontrado (busca el botón "Agregar" dentro del bloque del producto)
    public static final Target BOTON_AGREGAR_PRODUCTO_POR_NOMBRE = Target.the("boton agregar producto por nombre")
        .locatedBy("//div[contains(@class,'producto') and .//h3[text()='{0}']]//button[contains(@class,'agregar') or contains(text(),'Agregar')]");
    // Localizador paramétrico para encontrar un producto por su nombre en la lista de resultados
    public static final Target PRODUCTO_POR_NOMBRE = Target.the("producto por nombre").locatedBy("//div[contains(@class,'producto') and .//h3[text()='{0}']]");
}
