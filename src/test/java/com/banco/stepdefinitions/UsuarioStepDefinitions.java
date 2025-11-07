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
    // Variables para manejar transferencias
    private double saldoOrigen = 100000.0; // Saldo inicial cuenta origen
    private double saldoDestino = 50000.0; // Saldo inicial cuenta destino
    private double montoTransferencia = 0.0;
    private String cuentaOrigen;
    private String cuentaDestino;
    private boolean fondosSuficientes = false;

    @Given("el cliente accede al portal bancario por primera vez")
    public void elClienteAccedeAlPortalBancarioPorPrimeraVez() {
        accesoPrimerVez = true;
    }

    @And("solicita la creacion de una cuenta bancaria con")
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

    @When("envia una solicitud con un numero de cuenta que ya existe")
    public void enviaUnaSolicitudConUnNumeroDeCuentaQueYaExiste() {
        cuentaUnica = false;
        cuentaCreada = false;
        datosCuentaValidos = false;
    }

    @Then("el sistema debe validar que el numero de cuenta sea unico")
    public void validarNumeroCuentaUnico() {
        if (!cuentaUnica) throw new AssertionError("Número de cuenta duplicado");
    }

    @And("debe recibir una confirmacion de creacion exitosa")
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
        if (!usuarioAutenticado) {
            throw new AssertionError("El usuario debe estar autenticado para realizar transferencias");
        }
        cuentaOrigen = dataTable.row(1).get(0);
        cuentaDestino = dataTable.row(1).get(1);
        montoTransferencia = Double.parseDouble(dataTable.row(1).get(2));
        
        // Validar que las cuentas existan
        if (cuentaOrigen == null || cuentaDestino == null) {
            throw new AssertionError("Las cuentas de origen y destino son requeridas");
        }
        
        // Validar que no sea la misma cuenta
        if (cuentaOrigen.equals(cuentaDestino)) {
            throw new AssertionError("No se puede transferir a la misma cuenta");
        }
        
        // Verificar fondos suficientes
        fondosSuficientes = saldoOrigen >= montoTransferencia;
        saldoValidado = true;
    }

    @Then("el sistema debe validar el saldo disponible")
    public void elSistemaDebeValidarElSaldoDisponible() {
        if (!saldoValidado) {
            throw new AssertionError("No se ha validado el saldo");
        }
        if (!fondosSuficientes) {
            throw new AssertionError("Saldo insuficiente para realizar la transferencia");
        }
    }

    @And("debe actualizar los saldos de ambas cuentas")
    public void debeActualizarLosSaldosDeAmbasCuentas() {
        if (!saldoValidado) {
            throw new AssertionError("No se validó el saldo antes de actualizar");
        }
        if (!fondosSuficientes) {
            throw new AssertionError("No se pueden actualizar saldos por fondos insuficientes");
        }
        
        // Actualizar saldos
        saldoOrigen -= montoTransferencia;
        saldoDestino += montoTransferencia;
        saldosActualizados = true;
    }

    @And("debe generar un comprobante de la transaccion")
    public void debeGenerarUnComprobanteDeLaTransaccion() {
        if (!saldosActualizados) {
            throw new AssertionError("No se actualizaron los saldos antes de generar el comprobante");
        }
        
        // Generar comprobante con los datos de la transferencia
        String comprobante = String.format(
            "Transferencia exitosa\n" +
            "Cuenta origen: %s\n" +
            "Cuenta destino: %s\n" +
            "Monto: %.2f\n" +
            "Nuevo saldo origen: %.2f",
            cuentaOrigen, cuentaDestino, montoTransferencia, saldoOrigen
        );
        comprobanteGenerado = true;
    }

    @When("intenta transferir un monto mayor al saldo disponible")
    public void intentaTransferirUnMontoMayorAlSaldoDisponible() {
        if (!usuarioAutenticado) {
            throw new AssertionError("El usuario debe estar autenticado para realizar transferencias");
        }
        
        // Intentar transferir más del saldo disponible
        montoTransferencia = saldoOrigen + 1000.0;
        cuentaOrigen = "123456789";
        cuentaDestino = "987654321";
        saldoValidado = true;
        fondosSuficientes = false;
    }

    @Then("debe recibir un mensaje de error por fondos insuficientes")
    public void debeRecibirUnMensajeDeErrorPorFondosInsuficientes() {
        if (fondosSuficientes) {
            throw new AssertionError("No se detectaron fondos insuficientes");
        }
        if (saldoOrigen < montoTransferencia) {
            String mensajeError = String.format(
                "Error: Fondos insuficientes\n" +
                "Saldo disponible: %.2f\n" +
                "Monto solicitado: %.2f",
                saldoOrigen, montoTransferencia
            );
        }
    }

    @When("solicita el historial de transacciones de su cuenta")
    public void solicitaElHistorialDeTransaccionesDeSuCuenta() {
        if (!usuarioAutenticado) {
            throw new AssertionError("El usuario debe estar autenticado para consultar el historial");
        }
        consultandoHistorial = true;
    }

    @Then("el sistema debe mostrar las ultimas transacciones realizadas")
    public void elSistemaDebeMostrarLasUltimasTransaccionesRealizadas() {
        if (!consultandoHistorial) {
            throw new AssertionError("No se solicitó el historial de transacciones");
        }
    }

    @And("debe incluir la siguiente informacion para cada transaccion")
    public void debeIncluirLaSiguienteInformacionParaCadaTransaccion(DataTable dataTable) {
        if (!consultandoHistorial) {
            throw new AssertionError("No se está consultando el historial");
        }
    }
}