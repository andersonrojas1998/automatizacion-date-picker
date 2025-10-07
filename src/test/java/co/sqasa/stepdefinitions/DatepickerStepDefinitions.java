package co.sqasa.stepdefinitions;

import co.sqasa.questions.SelectedDate;
import co.sqasa.questions.TheField;
import co.sqasa.tasks.SelectTheDate;
import co.sqasa.tasks.TryToWrite;
import io.cucumber.java.Before;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;

public class DatepickerStepDefinitions {

    @Before
    public void setStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Dado("que el usuario abre la página de Datepicker")
    public void queElUsuarioAbreLaPaginaDeDatepicker() {
        OnStage.theActorCalled("Usuario").wasAbleTo(
            Open.url("https://jqueryui.com/datepicker/")
        );
    }

    @Cuando("selecciona el día {int} del mes actual")
    public void seleccionaElDiaDelMesActual(Integer day) {
        OnStage.theActorInTheSpotlight().attemptsTo(
            SelectTheDate.onCurrentMonth(day.toString())
        );
    }

    @Cuando("selecciona el día {int} del próximo mes")
    public void seleccionaElDiaDelProximoMes(Integer day) {
        OnStage.theActorInTheSpotlight().attemptsTo(
            SelectTheDate.onNextMonth(day.toString())
        );
    }

    @Entonces("la fecha seleccionada debe contener el día {string}")
    public void laFechaSeleccionadaDebeContenerElDia(String day) {
        OnStage.theActorInTheSpotlight().should(
            seeThat(SelectedDate.value(), containsString("/" + day + "/"))
        );
    }

    @Cuando("intenta ingresar una fecha manualmente en el campo de texto")
    public void intentaIngresarUnaFechaManualmente() {
        OnStage.theActorInTheSpotlight().attemptsTo(
            TryToWrite.inTheDateField()
        );
    }

    //@Entonces("el campo de fecha no debe permitir la edición manual")
    /*public void elCampoDeFechaNoDebePermitirLaEdicionManual() {
        OnStage.theActorInTheSpotlight().should(
            seeThat(TheField.isReadOnly(), is(true))
        );
    }*/
}
