package co.sqasa.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Switch;
import co.sqasa.userinterfaces.DatepickerPage;

public class SelectedDate implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        Switch.toFrame(DatepickerPage.IFRAME.resolveFor(actor)).performAs(actor);
        String value = DatepickerPage.DATE_INPUT.resolveFor(actor).getValue();
        Switch.toParentFrame().performAs(actor);
        return value;
    }

    public static SelectedDate value() {
        return new SelectedDate();
    }
}
