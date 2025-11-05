package com.banco.hooks;

import io.cucumber.java.Before;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

public class SetupHook {
    
    @Before
    public void prepararEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }
}
