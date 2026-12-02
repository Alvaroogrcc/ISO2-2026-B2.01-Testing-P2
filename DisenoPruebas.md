# Diseño de pruebas — Becas (Paso 2: Raul/Abraham)

## 1. Parametros

* Nota media
* Renta familiar
* Distancia al campus
* Grado de discapacidad
* Numero de hermanos

## 2. Casos de prueba

| Parametro | Tipo | Rango | Valores propuestos | Numero de valores |
| --- | --- | --- | --- | --- |
| Nota media | double | [0, 10] |  |  |
| Renta familiar | double | [0, +infinito) |  |  |
| Distancia al campus | double | [0, +infinito) |  |  |
| Grado de discapacidad | double | [0, 100] |  |  |
| Numero de hermanos | int | [0, +infinito) |  |  |

## 3. Tabla de verdad sobre condicion elegida

| a | b |
| --- | --- |
| 0 | 0 |
| 0 | 1 |
| 1 | 0 |
| 1 | 1 |
