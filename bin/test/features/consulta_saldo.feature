Feature: HU-002 Consulta de Saldo
  Como usuario
  Quiero consultar el saldo de mis cuentas
  Para conocer el estado de mis finanzas

  @auth
  Scenario: Consulta exitosa de saldo
    Given el usuario esta autenticado en el sistema
    When solicita consultar el saldo de su cuenta "123456789"
    Then el sistema debe mostrar el saldo actual
    And debe mostrar la fecha de la ultima actualizacion

  @auth
  Scenario: Consulta fallida por cuenta no existente
    Given el usuario esta autenticado en el sistema
    When solicita consultar una cuenta que no existe
    Then debe recibir un mensaje de error indicando que la cuenta no existe
