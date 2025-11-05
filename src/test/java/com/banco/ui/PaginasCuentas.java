package com.banco.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginasCuentas {
    public static final Target BOTON_NUEVA_CUENTA = Target.the("botón nueva cuenta").locatedBy("#boton-nueva-cuenta");
    public static final Target CAMPO_NUMERO_CUENTA = Target.the("campo número de cuenta").locatedBy("#campo-numero-cuenta");
    public static final Target SELECTOR_TIPO_CUENTA = Target.the("selector tipo de cuenta").locatedBy("#selector-tipo-cuenta");
    public static final Target CAMPO_SALDO_INICIAL = Target.the("campo saldo inicial").locatedBy("#campo-saldo-inicial");
    public static final Target SELECTOR_USUARIO_TITULAR = Target.the("selector usuario titular").locatedBy("#selector-usuario-titular");
    public static final Target BOTON_CREAR_CUENTA = Target.the("botón crear cuenta").locatedBy("#boton-crear-cuenta");
}
