package com.banco.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.Alert;

public class ConfirmacionCreacionCuenta implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        Alert alert = BrowseTheWeb.as(actor).getDriver().switchTo().alert();
        String mensaje = alert.getText();
        alert.accept();
        return mensaje;
    }

    public static ConfirmacionCreacionCuenta mensaje() {
        return new ConfirmacionCreacionCuenta();
    }
}
