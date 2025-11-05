package com.banco.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaRegistro {
    public static final Target CAMPO_IDENTIFICACION = Target.the("campo identificacion").locatedBy("#campo-identificacion");
    public static final Target CAMPO_NOMBRE_COMPLETO = Target.the("campo nombre completo").locatedBy("#campo-nombre-completo");
    public static final Target CAMPO_CORREO_ELECTRONICO = Target.the("campo correo electronico").locatedBy("#campo-correo-electronico");
    public static final Target BOTON_REGISTRAR_USUARIO = Target.the("boton registrar usuario").locatedBy("#boton-registrar-usuario");
}
