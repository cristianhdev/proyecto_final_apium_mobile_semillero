#language:es

Característica:  Registrar usuario app

  Antecedentes: Inicio sesion correcto
    Dado que me encuentro en la app LoginExample

  @Register
  Escenario: Creacion de una nueva cuenta
  Cuando de click en crear cuenta
  Y completo el formulario
  Entonces visualizo el mensaje "Hello world!"