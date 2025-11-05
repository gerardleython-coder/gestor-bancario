package com.banco.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import com.banco.ui.PaginaPerfil;
import com.banco.ui.PaginasCuentas;
import net.serenitybdd.screenplay.Tasks;

public class CrearCuenta implements Task {
    private final String numeroCuenta;
    private final String tipoCuenta;
    private final String saldoInicial;
    private final String usuarioTitular;

    public CrearCuenta(String numeroCuenta, String tipoCuenta, String saldoInicial, String usuarioTitular) {
        this.numeroCuenta = numeroCuenta;
        this.tipoCuenta = tipoCuenta;
        this.saldoInicial = saldoInicial;
        this.usuarioTitular = usuarioTitular;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            WaitUntil.the(PaginaPerfil.BOTON_CREAR_PRIMERA_CUENTA, isVisible()).forNoMoreThan(10).seconds(),
            Scroll.to(PaginaPerfil.BOTON_CREAR_PRIMERA_CUENTA),
            Click.on(PaginaPerfil.BOTON_CREAR_PRIMERA_CUENTA),
            WaitUntil.the(PaginasCuentas.BOTON_NUEVA_CUENTA, isVisible()).forNoMoreThan(10).seconds(),
            Enter.theValue(numeroCuenta).into(PaginasCuentas.CAMPO_NUMERO_CUENTA),
            SelectFromOptions.byValue(tipoCuenta.toLowerCase()).from(PaginasCuentas.SELECTOR_TIPO_CUENTA),
            Enter.theValue(saldoInicial).into(PaginasCuentas.CAMPO_SALDO_INICIAL),
            SelectFromOptions.byVisibleText(usuarioTitular).from(PaginasCuentas.SELECTOR_USUARIO_TITULAR),
            Click.on(PaginasCuentas.BOTON_CREAR_CUENTA)
        );
    }

    public static CrearCuenta registrarCuenta(String numeroCuenta, String tipoCuenta, String saldoInicial, String usuarioTitular) {
        return Tasks.instrumented(CrearCuenta.class, numeroCuenta, tipoCuenta, saldoInicial, usuarioTitular);
    }
}
