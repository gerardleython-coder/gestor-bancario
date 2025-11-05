package com.banco.stepdefinitions;

import io.cucumber.java.en.Given;
import net.serenitybdd.screenplay.actors.OnStage;

/**
 * Common step definitions used across multiple features.
 */
public class CommonStepDefinitions {

    @Given("el usuario está autenticado en el sistema")
    public void elUsuarioEstaAutenticadoEnElSistema() {
        OnStage.theActorCalled("usuario");
        OnStage.theActorInTheSpotlight().remember("autenticado", true);
    }

    @Given("el usuario está consultando su historial")
    public void elUsuarioEstaConsultandoSuHistorial() {
        OnStage.theActorCalled("usuario");
        OnStage.theActorInTheSpotlight().remember("autenticado", true);
        OnStage.theActorInTheSpotlight().remember("consultandoHistorial", true);
    }
}
