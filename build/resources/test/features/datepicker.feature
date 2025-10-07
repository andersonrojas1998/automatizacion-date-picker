Feature: Selección de fechas en JQuery UI Datepicker

  Background:
    Given que el usuario abre la página de Datepicker

  @Scenario1
  Scenario: Reserva de una cita seleccionando una fecha en el calendario
    When selecciona el día 15 del mes actual
    Then la fecha seleccionada debe contener el día "15"

  @Scenario2
  Scenario: Selección de una fecha específica en un mes diferente
    When selecciona el día 10 del próximo mes
    Then la fecha seleccionada debe contener el día "10"


