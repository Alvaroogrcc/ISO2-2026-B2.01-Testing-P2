# Diseño de pruebas — Becas (Paso 2: Raul/Abraham)

## Apartado 1. Pseudocódigo

```text
determinarBeca(notaMedia, rentaFamiliar, distanciaCampus,
               gradoDiscapacidad, numeroHermanos):
    si no datosValidos(notaMedia, rentaFamiliar, distanciaCampus,
                       gradoDiscapacidad, numeroHermanos):
        devolver "error"

    si gradoDiscapacidad >= 33 y notaMedia >= 5:
        devolver "Beca de Inclusion"

    si notaMedia >= 8.5 y rentaFamiliar < 30000:
        devolver "Beca de Excelencia"

    si notaMedia >= 6.5 y notaMedia < 8.5
       y rentaFamiliar < 20000 y distanciaCampus > 50:
        devolver "Beca de Residencia"

    si notaMedia >= 5 y rentaFamiliar < 15000 y numeroHermanos >= 3:
        devolver "Beca de Familia Numerosa"

    devolver "Sin Beca"

datosValidos(notaMedia, rentaFamiliar, distanciaCampus,
             gradoDiscapacidad, numeroHermanos):
    devolver finito(notaMedia) y notaMedia >= 0 y notaMedia <= 10
        y finito(rentaFamiliar) y rentaFamiliar >= 0
        y finito(distanciaCampus) y distanciaCampus >= 0
        y finito(gradoDiscapacidad) y gradoDiscapacidad >= 0
        y gradoDiscapacidad <= 100
        y numeroHermanos >= 0
```

## Apartado 2. Unidades de prueba

La unidad de prueba es la clase `Beca`, y dentro de ella el método público estático:

```java
public static String determinarBeca(double notaMedia, double rentaFamiliar,
        double distanciaCampus, double gradoDiscapacidad, int numeroHermanos)
```

## Apartado 3. Variables 

 `notaMedia` ,
 `rentaFamiliar` ,
 `distanciaCampus` ,
 `gradoDiscapacidad` ,
 `numeroHermanos` 


## Apartado 4. Valores de prueba



| Parámetro | Tipo | Clases de equivalencia | Valores de prueba | nº |
|---|---|---|---|---|
| `notaMedia` | `double` | `(-∞,0) [0,5) [5,6.5) [6.5,8.5) [8.5,10] (10,+∞)` | Clase de Equivalencia: `-1`, `2`, `5.5`, `7.5`, `9.5`, `11` / Valores Límite: `-0.1`, `0`, `4.9`, `5`, `6.4`, `6.5`, `8.4`, `8.5`, `10`, `10.1` / Conjetura de Errores: `NaN`, `+∞` | 18 |
| `rentaFamiliar` | `double` | `(-∞,0) [0,15000) [15000,20000) [20000,30000) [30000,+∞)` | Clase de Equivalencia: `-1000`, `5000`, `17000`, `25000`, `40000` / Valores Límite: `-0.1`, `0`, `14999`, `15000`, `19999`, `20000`, `29999`, `30000` / Conjetura de Errores: `NaN`, `+∞` | 15 |
| `distanciaCampus` | `double` | `(-∞,0) [0,50] (50,+∞)` | Clase de Equivalencia: `-5`, `25`, `100` / Valores Límite: `-0.1`, `0`, `49.9`, `50`, `50.1` / Conjetura de Errores: `NaN`, `+∞` | 10 |
| `gradoDiscapacidad` | `double` | `(-∞,0) [0,33) [33,100] (100,+∞)` | Clase de Equivalencia: `-5`, `10`, `50`, `150` / Valores Límite: `-0.1`, `0`, `32.9`, `33`, `100`, `100.1` / Conjetura de Errores: `NaN`, `+∞` | 12 |
| `numeroHermanos` | `int` | `(-∞,0) [0,3) [3,+∞)` | Clase de Equivalencia: `-2`, `1`, `5` / Valores Límite: `-1`, `0`, `2`, `3` / Conjetura de Errores: `100` | 8 |

Total de valores = **63**.


## Apartado 5. Máximo de casos (n-wise)

Máximo = 18 * 15 * 10 * 12 * 8 = **259.200 casos**.


## Apartado 6. Each use (18 casos)

Se coge notaMedia porque es la que tiene más casos de prueba (18). Las demás variables se rotan entre sus clases de equivalencia y valores límite para que el conjunto no sea trivial.

| # | notaMedia | rentaFamiliar | distanciaCampus | gradoDiscapacidad | numeroHermanos | Esperado |
|---|---|---|---|---|---|---|
| 1 | -1 | 5000 | 25 | 10 | 1 | error |
| 2 | -0.1 | 5000 | 25 | 10 | 1 | error |
| 3 | 0 | 17000 | 100 | 50 | 5 | Sin Beca |
| 4 | 2 | 25000 | 25 | 10 | 1 | Sin Beca |
| 5 | 4.9 | 40000 | 100 | 50 | 5 | Sin Beca |
| 6 | 5 | 10000 | 10 | 10 | 3 | Beca de Familia Numerosa |
| 7 | 5.5 | 16000 | 100 | 10 | 1 | Sin Beca |
| 8 | 6.4 | 19000 | 100 | 10 | 5 | Sin Beca |
| 9 | 6.5 | 19999 | 100 | 10 | 1 | Beca de Residencia |
| 10 | 7.5 | 20000 | 100 | 10 | 5 | Sin Beca |
| 11 | 8.4 | 25000 | 100 | 10 | 1 | Sin Beca |
| 12 | 8.5 | 29999 | 25 | 10 | 5 | Beca de Excelencia |
| 13 | 9.5 | 30000 | 100 | 50 | 1 | Beca de Inclusion |
| 14 | 10 | 30000 | 25 | 10 | 5 | Sin Beca |
| 15 | 10.1 | 5000 | 25 | 10 | 1 | error |
| 16 | 11 | 5000 | 25 | 10 | 1 | error |
| 17 | NaN | 5000 | 25 | 10 | 1 | error |
| 18 | +∞ | 5000 | 25 | 10 | 1 | error |


## Apartado 7. Pairwise (30 casos)

Las dos variables con más clases de equivalencia son notaMedia con 6 y rentaFamiliar con 5, por lo que el  mínimo es 6 * 5 = 30 casos, cada fila combina una clase de notaMedia con una de rentaFamiliar. Las otras tres variables se alternan entre sus clases, de modo que cada una aparezca junto a varias clases de las dos variables principales.

| # | notaMedia | rentaFamiliar | distanciaCampus | gradoDiscapacidad | numeroHermanos | Esperado |
|---|---|---|---|---|---|---|
| 1 | -1 | -1000 | -5 | 150 | -2 | error |
| 2 | -1 | 5000 | 25 | 10 | 1 | error |
| 3 | -1 | 17000 | 100 | 50 | 5 | error |
| 4 | -1 | 25000 | -5 | -5 | -2 | error |
| 5 | -1 | 40000 | 25 | 10 | 1 | error |
| 6 | 2 | -1000 | 100 | 150 | 5 | error |
| 7 | 2 | 5000 | 25 | -5 | -2 | error |
| 8 | 2 | 17000 | 100 | 10 | 5 | Sin Beca |
| 9 | 2 | 25000 | 25 | 50 | 1 | Sin Beca |
| 10 | 2 | 40000 | 100 | 10 | 5 | Sin Beca |
| 11 | 5.5 | -1000 | 25 | 50 | 1 | error |
| 12 | 5.5 | 5000 | 100 | 10 | 5 | Beca de Familia Numerosa |
| 13 | 5.5 | 17000 | 25 | 50 | 1 | Beca de Inclusion |
| 14 | 5.5 | 25000 | 100 | 10 | 5 | Sin Beca |
| 15 | 5.5 | 40000 | 25 | 50 | 1 | Beca de Inclusion |
| 16 | 7.5 | -1000 | 100 | 10 | 5 | error |
| 17 | 7.5 | 5000 | 25 | 50 | 1 | Beca de Inclusion |
| 18 | 7.5 | 17000 | 100 | 10 | 5 | Beca de Residencia |
| 19 | 7.5 | 25000 | 25 | 50 | 1 | Beca de Inclusion |
| 20 | 7.5 | 40000 | 100 | 10 | 5 | Sin Beca |
| 21 | 9.5 | -1000 | 25 | 10 | 1 | error |
| 22 | 9.5 | 5000 | 100 | 50 | 5 | Beca de Inclusion |
| 23 | 9.5 | 17000 | 25 | 10 | 1 | Beca de Excelencia |
| 24 | 9.5 | 25000 | 100 | 10 | 5 | Beca de Excelencia |
| 25 | 9.5 | 40000 | 25 | 50 | 1 | Beca de Inclusion |
| 26 | 11 | -1000 | 100 | 150 | -2 | error |
| 27 | 11 | 5000 | 25 | 10 | 5 | error |
| 28 | 11 | 17000 | 100 | 50 | 1 | error |
| 29 | 11 | 25000 | -5 | -5 | -2 | error |
| 30 | 11 | 40000 | 25 | 10 | 5 | error |



## Apartado 8. Cobertura de decisiones (8 casos)

D0 = `!datosValidos(...)` (datos inválidos).
D1 = `gradoDiscapacidad >= 33 && notaMedia >= 5` → Inclusión.
D2 = `notaMedia >= 8.5 && rentaFamiliar < 30000` → Excelencia.
D3 = `notaMedia >= 6.5 && notaMedia < 8.5 && rentaFamiliar < 20000 && distanciaCampus > 50` → Residencia.
D4 = `notaMedia >= 5 && rentaFamiliar < 15000 && numeroHermanos >= 3` → Familia Numerosa.

| # | notaMedia | rentaFamiliar | distanciaCampus | gradoDiscapacidad | numeroHermanos | Decisión | Esperado |
|---|---|---|---|---|---|---|---|
| 1 | -1 | 5000 | 25 | 10 | 1 | D0 = V | error |
| 2 | 6 | 10000 | 10 | 50 | 1 | D1 = V | Beca de Inclusion |
| 3 | 9 | 25000 | 10 | 10 | 1 | D2 = V | Beca de Excelencia |
| 4 | 7 | 15000 | 60 | 10 | 1 | D3 = V | Beca de Residencia |
| 5 | 5.5 | 10000 | 10 | 10 | 4 | D4 = V | Beca de Familia Numerosa |
| 6 | 2 | 25000 | 10 | 10 | 0 | todas = F | Sin Beca |
| 7 | 9.5 | 5000 | 10 | 50 | 1 | D1 = V, D2 = V | Beca de Inclusion |
| 8 | 9 | 10000 | 10 | 10 | 5 | D2 = V, D4 = V | Beca de Excelencia |



## Apartado 9. MC/DC

D0 es el resultado de `datosValidos(...)`, un `&&` de 11 operandos. ✓ marca las filas elegidas.

### D0 = A: finito(nota), B: nota≥0, C: nota≤10, D: finito(renta), E: renta≥0, F: finito(distancia), G: distancia≥0, H: finito(discapacidad), I: discapacidad≥0, J: discapacidad≤100, K: hermanos≥0

| A | B | C | D | E | F | G | H | I | J | K | ∧ | Dominante | |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| T | T | T | T | T | T | T | T | T | T | T | T | A, B, C, D, E, F, G, H, I, J, K | ✓ |
| F | T | T | T | T | T | T | T | T | T | T | F | A | ✓ |
| T | F | T | T | T | T | T | T | T | T | T | F | B | ✓ |
| T | T | F | T | T | T | T | T | T | T | T | F | C | ✓ |
| T | T | T | F | T | T | T | T | T | T | T | F | D | ✓ |
| T | T | T | T | F | T | T | T | T | T | T | F | E | ✓ |
| T | T | T | T | T | F | T | T | T | T | T | F | F | ✓ |
| T | T | T | T | T | T | F | T | T | T | T | F | G | ✓ |
| T | T | T | T | T | T | T | F | T | T | T | F | H | ✓ |
| T | T | T | T | T | T | T | T | F | T | T | F | I | ✓ |
| T | T | T | T | T | T | T | T | T | F | T | F | J | ✓ |
| T | T | T | T | T | T | T | T | T | T | F | F | K | ✓ |


### D1 = A: gradoDiscapacidad ≥ 33, B: notaMedia ≥ 5

| A | B | A∧B | Dominante | |
|---|---|---|---|---|
| F | F | F | A, B | |
| F | T | F | A | ✓ |
| T | F | F | B | ✓ |
| T | T | T | A, B | ✓ |

### D2 = A: notaMedia ≥ 8.5, B: rentaFamiliar < 30000

| A | B | A∧B | Dominante | |
|---|---|---|---|---|
| F | F | F | A, B | |
| F | T | F | A | ✓ |
| T | F | F | B | ✓ |
| T | T | T | A, B | ✓ |


### D3 = A: notaMedia ≥ 6.5, B: notaMedia < 8.5, C: rentaFamiliar < 20000, D: distanciaCampus > 50

| A | B | C | D | ∧ | Dominante | |
|---|---|---|---|---|---|---|
| F | F | F | F | F | — | ✕ (A y B incompatibles) |
| F | F | F | T | F | — | ✕ (A y B incompatibles) |
| F | F | T | F | F | — | ✕ (A y B incompatibles) |
| F | F | T | T | F | — | ✕ (A y B incompatibles) |
| F | T | F | F | F | A | |
| F | T | F | T | F | A | |
| F | T | T | F | F | A | |
| F | T | T | T | F | A | ✓ |
| T | F | F | F | F | B | |
| T | F | F | T | F | B | |
| T | F | T | F | F | — | ✕ (Excelencia devuelve antes) |
| T | F | T | T | F | — | ✕ (Excelencia devuelve antes) |
| T | T | F | F | F | C | |
| T | T | F | T | F | C | ✓ |
| T | T | T | F | F | D | ✓ |
| T | T | T | T | T | A, B, C, D | ✓ |


### D4 = A: notaMedia ≥ 5, B: rentaFamiliar < 15000, C: numeroHermanos ≥ 3

| A | B | C | ∧ | Dominante | |
|---|---|---|---|---|---|
| F | F | F | F | A, B, C | |
| F | F | T | F | A, B | |
| F | T | F | F | A, C | |
| F | T | T | F | A | ✓ |
| T | F | F | F | B, C | |
| T | F | T | F | B | ✓ |
| T | T | F | F | C | ✓ |
| T | T | T | T | A, B, C | ✓ |

### Suite MC/DC consolidada (25 casos)

| # | nota | renta | dist | disc | herm | Esperado | Cubre |
|---|---|---|---|---|---|---|---|
| 1 | NaN | 5000 | 25 | 10 | 1 | error | D0-A |
| 2 | -1 | 5000 | 25 | 10 | 1 | error | D0-B |
| 3 | 11 | 5000 | 25 | 10 | 1 | error | D0-C |
| 4 | 5 | +∞ | 25 | 10 | 1 | error | D0-D |
| 5 | 5 | -1 | 25 | 10 | 1 | error | D0-E |
| 6 | 5 | 5000 | NaN | 10 | 1 | error | D0-F |
| 7 | 5 | 5000 | -1 | 10 | 1 | error | D0-G |
| 8 | 5 | 5000 | 25 | NaN | 1 | error | D0-H |
| 9 | 5 | 5000 | 25 | -1 | 1 | error | D0-I |
| 10 | 5 | 5000 | 25 | 101 | 1 | error | D0-J |
| 11 | 5 | 5000 | 25 | 10 | -1 | error | D0-K |
| 12 | 6 | 10000 | 10 | 50 | 1 | Beca de Inclusion | D0 (todo T); D1 (T,T) |
| 13 | 6 | 10000 | 10 | 10 | 1 | Sin Beca | D1 (F,T) |
| 14 | 2 | 10000 | 10 | 33 | 1 | Sin Beca | D1 (T,F) |
| 15 | 9 | 25000 | 10 | 10 | 1 | Beca de Excelencia | D2 (T,T) |
| 16 | 9 | 30000 | 10 | 10 | 1 | Sin Beca | D2 (T,F) |
| 17 | 8.4 | 25000 | 10 | 10 | 1 | Sin Beca | D2 (F,T) |
| 18 | 7 | 15000 | 60 | 10 | 1 | Beca de Residencia | D3 (T,T,T,T) |
| 19 | 7 | 20000 | 60 | 10 | 1 | Sin Beca | D3 (T,T,F,T) |
| 20 | 7 | 15000 | 50 | 10 | 1 | Sin Beca | D3 (T,T,T,F) |
| 21 | 6 | 15000 | 60 | 10 | 1 | Sin Beca | D3 (F,T,T,T) |
| 22 | 5.5 | 10000 | 10 | 10 | 3 | Beca de Familia Numerosa | D4 (T,T,T) |
| 23 | 5.5 | 10000 | 10 | 10 | 1 | Sin Beca | D4 (T,T,F) |
| 24 | 5.5 | 15000 | 10 | 10 | 3 | Sin Beca | D4 (T,F,T) |
| 25 | 4 | 10000 | 10 | 10 | 3 | Sin Beca | D4 (F,T,T) |

## Apartado 10. Comentarios

| Criterio | Casos |
|---|---|
| Decisiones | 8 |
| MC/DC | 25 |
| Each use | 18 |
| Pairwise | 30 |
| n-wise | 259.200 |
