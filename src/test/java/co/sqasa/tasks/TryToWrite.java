package co.sqasa.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Switch;
import co.sqasa.userinterfaces.DatepickerPage;

public class TryToWrite implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Switch.toFrame(DatepickerPage.IFRAME.resolveFor(actor)),
            Enter.theValue("10/10/2025").into(DatepickerPage.DATE_INPUT),
            Switch.toParentFrame()
        );
    }

    public static TryToWrite inTheDateField() {
        return Tasks.instrumented(TryToWrite.class);
    }
}
