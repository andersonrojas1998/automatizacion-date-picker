package co.sqasa.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.actions.Switch;
import co.sqasa.userinterfaces.DatepickerPage;
import org.openqa.selenium.Keys;

public class TheField implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        // Cambiar al iframe
        Switch.toFrame(DatepickerPage.IFRAME.resolveFor(actor)).performAs(actor);

        // Guardar valor inicial
        String valorInicial = DatepickerPage.DATE_INPUT.resolveFor(actor).getValue();

        // Intentar escribir un valor
        DatepickerPage.DATE_INPUT.resolveFor(actor).sendKeys("9999");

        // Leer valor después de intentar escribir
        String valorFinal = DatepickerPage.DATE_INPUT.resolveFor(actor).getValue();

        // Volver al contenido principal
        Switch.toParentFrame().performAs(actor);

        // Retornar true si el valor no cambió (no se permite edición manual)
        return valorInicial.equals(valorFinal);
    }

    public static TheField isReadOnly() {
        return new TheField();
    }
}
