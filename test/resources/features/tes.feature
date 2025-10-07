# language: es
Funcionalidad: Selección de fechas en JQuery UI Datepicker

  Antecedentes:
    Dado que el usuario abre la página de Datepicker

  @Scenario1
  Escenario: Reserva de una cita seleccionando una fecha en el calendario
    Cuando selecciona el día 15 del mes actual
    Entonces la fecha seleccionada debe contener el día "15"

  @Scenario2
  Escenario: Selección de una fecha específica en un mes diferente
    Cuando selecciona el día 10 del próximo mes
    Entonces la fecha seleccionada debe contener el día "10"

  @Scenario3
  Escenario: Validación de campo bloqueado
    Cuando intenta ingresar una fecha manualmente en el campo de texto
    Entonces el campo de fecha no debe permitir la edición manual