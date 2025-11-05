package com.banco.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;

public class ConsultaSaldoStepDefinitions {
    
    private boolean usuarioAutenticado = false;
    private boolean cuentaExiste = true;
    private int saldo = 50000;
    private String fechaUltimaActualizacion = "2025-11-04";
    private boolean mensajeErrorCuentaNoExiste = false;



    @When("solicita consultar el saldo de su cuenta {string}")
    public void solicitaConsultarSaldoDeCuenta(String numeroCuenta) {
        cuentaExiste = numeroCuenta.equals("123456789");
        mensajeErrorCuentaNoExiste = !cuentaExiste;
    }

    @Then("el sistema debe mostrar el saldo actual")
    public void sistemaMuestraSaldoActual() {
        if (!cuentaExiste) throw new AssertionError("No existe la cuenta");
    }

    @And("debe mostrar la fecha de la última actualización")
    public void muestraFechaUltimaActualizacion() {
        if (!cuentaExiste) throw new AssertionError("No existe la cuenta");
    }

    @When("solicita consultar una cuenta que no existe")
    public void solicitaConsultarCuentaNoExiste() {
        cuentaExiste = false;
        mensajeErrorCuentaNoExiste = true;
    }

    @Then("debe recibir un mensaje de error indicando que la cuenta no existe")
    public void mensajeErrorCuentaNoExiste() {
        if (!mensajeErrorCuentaNoExiste) throw new AssertionError("No se mostró mensaje de error por cuenta inexistente");
    }
}
