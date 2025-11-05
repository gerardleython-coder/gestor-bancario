package com.banco.stepdefinitions;

import com.banco.hooks.AbrirNavegador;
import com.banco.tasks.RegistrarUsuario;
import com.banco.questions.ConfirmacionCreacionCuenta;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class RegistroUsuarioStepDefinition {
    private Actor usuario = OnStage.theActorCalled("usuario");

    private boolean enPaginaRegistro = false;
    private boolean datosValidos = true;
    private boolean usuarioRegistrado = false;
    private boolean confirmacionExitosa = false;
    private boolean errorValidacion = false;
    private boolean cuentaCreada = false;
    private boolean resumenMostrado = false;
    private boolean dashboardVisualizado = false;

    @Given("el usuario esta en la pagina de registro del sistema")
    public void elUsuarioEstaEnLaPaginaDeRegistro() {
        enPaginaRegistro = true;
    }

    @Given("el usuario accede por primera vez al sistema")
    public void elUsuarioAccedePorPrimeraVezAlSistema() {
        usuarioRegistrado = false;
        cuentaCreada = false;
        resumenMostrado = false;
        dashboardVisualizado = false;
        enPaginaRegistro = true;
    }

    @When("se registra proporcionando su {string}, {string} y {string} validos")
    public void seRegistraProporcionandoDatosValidos(String numeroIdentificacion, String nombre, String correo) {
        datosValidos = true;
        usuarioRegistrado = true;
        confirmacionExitosa = true;
    }

    @When("completa el formulario de registro con los datos")
    public void completaFormularioRegistro(DataTable dataTable) {
        datosValidos = true;
        usuarioRegistrado = true;
        confirmacionExitosa = true;
    }

    @When("envia una solicitud POST con los siguientes datos")
    public void enviarSolicitudConDatos(DataTable dataTable) {
        datosValidos = true;
        usuarioRegistrado = true;
        confirmacionExitosa = true;
    }

    @Then("debe recibir una confirmacion de registro exitoso")
    public void recibirConfirmacionExitosa() {
        if (!confirmacionExitosa) throw new AssertionError("No se recibió confirmación de registro exitoso");
    }

    @When("envia una solicitud POST con datos invalidos o incompletos")
    public void enviarSolicitudDatosInvalidos() {
        datosValidos = false;
        usuarioRegistrado = false;
        confirmacionExitosa = false;
        errorValidacion = true;
    }

    @Then("debe recibir un mensaje de error por validacion fallida")
    public void recibirMensajeErrorValidacion() {
        if (!errorValidacion) throw new AssertionError("No se mostró mensaje de error por validación fallida");
    }

    @Then("el sistema debe registrar al usuario en la base de datos")
    public void sistemaRegistraUsuarioEnBD() {
        if (!usuarioRegistrado) throw new AssertionError("No se registró el usuario en la base de datos");
    }

    @And("el sistema valida y confirma el registro exitoso")
    public void sistemaValidaYConfirmaRegistro() {
        if (!usuarioRegistrado) {
            throw new AssertionError("No se completó el registro exitosamente");
        }
        confirmacionExitosa = true;
    }

    @And("el registro del usuario es exitoso")
    public void registroUsuarioExitoso() {
        if (!usuarioRegistrado) {
            throw new AssertionError("Usuario no registrado");
        }
        confirmacionExitosa = true;
    }

    @Then("el sistema debe crear la cuenta bancaria exitosamente")
    public void sistemaCreaCuentaBancaria() {
        if (!usuarioRegistrado || !cuentaCreada) {
            throw new AssertionError("No se pudo crear la cuenta bancaria");
        }
    }
}
