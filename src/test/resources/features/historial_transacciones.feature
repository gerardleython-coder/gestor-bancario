Feature: HU-004 Consulta de Historial de Transacciones
  Como usuario
  Quiero consultar el historial de transacciones
  Para hacer seguimiento de mis movimientos bancarios

  Scenario: Consulta exitosa de historial
    Given el usuario está autenticado en el sistema
    When solicita el historial de transacciones de su cuenta
    Then el sistema debe mostrar las últimas transacciones realizadas
    And debe incluir la siguiente información para cada transacción
      | fecha | tipo | monto | descripciÃ³n | estado |

  Scenario: Filtrado de transacciones por fecha
    Given el usuario está consultando su historial
    When aplica un filtro por rango de fechas
    Then debe ver solo las transacciones del período seleccionado
