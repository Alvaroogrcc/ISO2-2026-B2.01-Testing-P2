# Diseño de pruebas — Becas (Paso 2: Raul/Abraham)

## 1. Parametros
 -1. notaMedia : double
 -2. rentaFamiliar : double
 -3. distanciaCampus : double
 -4. gradoDiscapacidad : double
 -5. numeroHermanos : int


## 2. Casos de prueba

| Parametro | Tipo | Rango | Valores propuestos | Numero de valores |
| --- | --- | --- | --- | --- |
| notaMedia  | (double) | `(-∞, 0)[0,5)[5,6.5)[6.5,8.5)[8.5,10](10,+∞)`| `-1, 2, 5.5, 7.5, 9.5, 11 / 0, 5, 6.5, 8.5, 10 / 1, 4, 6, 7, 8, 9 / 100`| `18`|
| rentaFamiliar  | (double) | `(-∞, 0)[0,15000)[15000, 20000)[20000,30000)[30000,+∞)`| | |
| distanciaCampus  | (double) | `(-∞, 0)[0,50)[50,+∞)`| | |
| gradoDiscapacidad  | (double) | `(-∞, 0)[0,33)[33,100](100,+∞)`| | |
| numeroHermanos  | (int) | `(-∞, 0)[0,3)[3,+∞)`| | |


## 3. Tabla de verdad sobre condicion elegida

| a | b |
| --- | --- |
| 0 | 0 |
| 0 | 1 |
| 1 | 0 |
| 1 | 1 |
