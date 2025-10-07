package co.sqasa.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Switch;
import co.sqasa.userinterfaces.DatepickerPage;

public class SelectTheDate implements Task {

    private final String day;
    private final boolean isNextMonth;

    public SelectTheDate(String day, boolean isNextMonth) {
        this.day = day;
        this.isNextMonth = isNextMonth;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            // Cambiar al iframe
            Switch.toFrame(DatepickerPage.IFRAME.resolveFor(actor)),
            // Hacer clic en el campo de fecha
            Click.on(DatepickerPage.DATE_INPUT)
        );

        if (isNextMonth) {
            actor.attemptsTo(
                Click.on(DatepickerPage.NEXT_MONTH_BUTTON)
            );
        }

        actor.attemptsTo(
            Click.on(DatepickerPage.getDay(day)),
            Switch.toParentFrame() // Volver al contenido principal
        );
    }

    public static SelectTheDate onCurrentMonth(String day) {
        return Tasks.instrumented(SelectTheDate.class, day, false);
    }

    public static SelectTheDate onNextMonth(String day) {
        return Tasks.instrumented(SelectTheDate.class, day, true);
    }
}
