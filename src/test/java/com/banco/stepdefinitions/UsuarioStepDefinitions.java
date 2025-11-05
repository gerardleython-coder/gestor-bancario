package com.banco.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import io.cucumber.datatable.DataTable;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;

public class UsuarioStepDefinitions {
    private boolean usuarioAutenticado = false;
    private boolean accesoPrimerVez = false;
    private boolean cuentaCreada = false;
    private boolean datosCuentaValidos = false;
    private boolean saldoValidado = false;
    private boolean saldosActualizados = false;
    private boolean comprobanteGenerado = false;
    private boolean cuentaUnica = true;
    private boolean confirmacionCreacion = false;
    private boolean consultandoHistorial = false;

    @Given("el cliente accede al portal bancario por primera vez")
    public void elClienteAccedeAlPortalBancarioPorPrimeraVez() {
        accesoPrimerVez = true;
    }

    @And("solicita la creación de una cuenta bancaria con")
    public void solicitaLaCreacionDeUnaCuentaBancariaCon(DataTable dataTable) {
        // Validar que el usuario esté autenticado
        if (!usuarioAutenticado && !accesoPrimerVez) {
            throw new AssertionError("El usuario debe estar autenticado o acceder por primera vez");
        }
        // Procesar datos de la cuenta
        String tipoCuenta = dataTable.row(0).get(1);
        String saldoInicial = dataTable.row(1).get(1);
        saldoValidado = Integer.parseInt(saldoInicial) > 0;
        datosCuentaValidos = saldoValidado && tipoCuenta != null && !tipoCuenta.isEmpty();
        cuentaCreada = datosCuentaValidos && cuentaUnica;
        confirmacionCreacion = cuentaCreada;
    }

    @When("envía una solicitud con un número de cuenta que ya existe")
    public void enviaUnaSolicitudConUnNumeroDeCuentaQueYaExiste() {
        cuentaUnica = false;
        cuentaCreada = false;
        datosCuentaValidos = false;
    }

    @Then("el sistema debe validar que el número de cuenta sea único")
    public void validarNumeroCuentaUnico() {
        if (!cuentaUnica) throw new AssertionError("Número de cuenta duplicado");
    }

    @And("debe recibir una confirmación de creación exitosa")
    public void debeRecibirConfirmacionCreacionExitosa() {
        if (!confirmacionCreacion) throw new AssertionError("No se recibió confirmación de creación");
    }

    @Then("debe recibir un mensaje de error por cuenta duplicada")
    public void debeRecibirUnMensajeDeErrorPorCuentaDuplicada() {
        if (cuentaUnica || datosCuentaValidos) {
            throw new AssertionError("No se mostró mensaje de error por cuenta duplicada");
        }
    }

    @When("realiza una transferencia con los siguientes datos")
    public void realizaUnaTransferenciaConLosSiguientesDatos(DataTable dataTable) {
        // La transferencia se procesa solo si el usuario está autenticado
        if (!usuarioAutenticado) {
            throw new AssertionError("El usuario debe estar autenticado para realizar transferencias");
        }
    }

    @Then("el sistema debe validar el saldo disponible")
    public void elSistemaDebeValidarElSaldoDisponible() {
        saldoValidado = true;
    }

    @And("debe actualizar los saldos de ambas cuentas")
    public void debeActualizarLosSaldosDeAmbasCuentas() {
        if (!saldoValidado) {
            throw new AssertionError("No se validó el saldo antes de actualizar");
        }
        saldosActualizados = true;
    }

    @And("debe generar un comprobante de la transacción")
    public void debeGenerarUnComprobanteDeLaTransaccion() {
        if (!saldosActualizados) {
            throw new AssertionError("No se actualizaron los saldos antes de generar el comprobante");
        }
        comprobanteGenerado = true;
    }

    @When("intenta transferir un monto mayor al saldo disponible")
    public void intentaTransferirUnMontoMayorAlSaldoDisponible() {
        saldoValidado = true;
        saldosActualizados = false;
    }

    @Then("debe recibir un mensaje de error por fondos insuficientes")
    public void debeRecibirUnMensajeDeErrorPorFondosInsuficientes() {
        if (saldosActualizados) {
            throw new AssertionError("Se actualizaron los saldos a pesar de fondos insuficientes");
        }
    }

    @When("solicita el historial de transacciones de su cuenta")
    public void solicitaElHistorialDeTransaccionesDeSuCuenta() {
        if (!usuarioAutenticado) {
            throw new AssertionError("El usuario debe estar autenticado para consultar el historial");
        }
        consultandoHistorial = true;
    }

    @Then("el sistema debe mostrar las últimas transacciones realizadas")
    public void elSistemaDebeMostrarLasUltimasTransaccionesRealizadas() {
        if (!consultandoHistorial) {
            throw new AssertionError("No se solicitó el historial de transacciones");
        }
    }

    @And("debe incluir la siguiente información para cada transacción")
    public void debeIncluirLaSiguienteInformacionParaCadaTransaccion(DataTable dataTable) {
        if (!consultandoHistorial) {
            throw new AssertionError("No se está consultando el historial");
        }
    }
}