package com.banco.runners;

import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;
import io.cucumber.junit.CucumberOptions;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = "com.banco.stepdefinitions",
    snippets = CucumberOptions.SnippetType.CAMELCASE,
    tags = "@auth"
)
public class TestRunnerRegistroUsuario {}
