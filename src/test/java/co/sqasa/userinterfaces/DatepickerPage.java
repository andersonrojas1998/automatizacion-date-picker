package co.sqasa.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class DatepickerPage {

    public static final Target IFRAME = Target.the("Iframe del Datepicker")
            .located(By.className("demo-frame"));

    public static final Target DATE_INPUT = Target.the("Campo de texto de la fecha")
            .located(By.id("datepicker"));

    public static final Target NEXT_MONTH_BUTTON = Target.the("Botón de mes siguiente")
            .located(By.xpath("//span[text()='Next']"));

    public static Target getDay(String day) {
        return Target.the("Día " + day + " del calendario")
                .located(By.xpath("//a[text()='" + day + "']"));
    }
}
