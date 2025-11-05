Feature: HU-003 Transferencia entre Cuentas
  Como usuario
  Quiero realizar transferencias entre cuentas
  Para mover mi dinero segÃºn mis necesidades

  Scenario: Transferencia exitosa entre cuentas
    Given el usuario estÃ¡ autenticado en el sistema
    When realiza una transferencia con los siguientes datos
      | cuenta_origen    | cuenta_destino   | monto    |
      | 123456789       | 987654321        | 50000    |
    Then el sistema debe validar el saldo disponible
    And debe actualizar los saldos de ambas cuentas
    And debe generar un comprobante de la transacciÃ³n

  Scenario: Transferencia fallida por saldo insuficiente
    Given el usuario estÃ¡ autenticado en el sistema
    When intenta transferir un monto mayor al saldo disponible
    Then debe recibir un mensaje de error por fondos insuficientes
