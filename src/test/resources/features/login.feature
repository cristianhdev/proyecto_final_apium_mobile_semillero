#language: es

Característica:  Verificar login app

  @LoginSuccess
  Escenario: Inicio sesion correcto
    Dado que me encuentro en la app LoginExample
    Cuando ingreso las credenciales de usuario "pruebas@hotmail.com" y "123456"
    Entonces visualizo el mensaje "Hello world!"