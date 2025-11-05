package com.banco.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import com.banco.ui.PaginaInicio;
import com.banco.ui.PaginaRegistro;

public class RegistrarUsuario implements Task {
    private final String identificacion;
    private final String nombre;
    private final String correo;

    public RegistrarUsuario(String identificacion, String nombre, String correo) {
        this.identificacion = identificacion;
        this.nombre = nombre;
        this.correo = correo;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Click.on(PaginaInicio.BOTON_REGISTRO),
            WaitUntil.the(PaginaRegistro.CAMPO_IDENTIFICACION, isVisible()).forNoMoreThan(10).seconds(),
            Enter.theValue(identificacion).into(PaginaRegistro.CAMPO_IDENTIFICACION),
            Enter.theValue(nombre).into(PaginaRegistro.CAMPO_NOMBRE_COMPLETO),
            Enter.theValue(correo).into(PaginaRegistro.CAMPO_CORREO_ELECTRONICO),
            Click.on(PaginaRegistro.BOTON_REGISTRAR_USUARIO)
        );
    }

    public static RegistrarUsuario crearUsuario(String identificacion, String nombre, String correo) {
        return Tasks.instrumented(RegistrarUsuario.class, identificacion, nombre, correo);
    }
}
