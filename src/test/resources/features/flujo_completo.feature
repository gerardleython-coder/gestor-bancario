Feature: GestiÃ³n bancaria integral
  Scenario outline: Proceso completo de gestiÃ³n bancaria
    Given el usuario ha iniciado sesiÃ³n en su cuenta bancaria
    When consulta el saldo de su cuenta principal
    And realiza una transferencia por <monto> pesos
    Then el sistema actualiza el saldo correctamente
    And genera un comprobante de la operaciÃ³n
    But si el saldo es insuficiente muestra error
