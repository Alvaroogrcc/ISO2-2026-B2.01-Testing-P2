# Resultados de testing

- **Fecha:** 13/12/2026
- **Rama:** `hotfix`
- **Comando ejecutado:** `mvn clean verify`
- **Entorno:** Java 25 (Temurin 25.0.5.1) y Maven 3.9.16

## Resultados de Surefire

Informe: `target/surefire-reports/TEST-beca.BecaTest.xml`

| Métrica | Valor |
|---|---|
| Tests ejecutados | 81 |
| Fallos | 0 |
| Errores | 0 |
| Omitidos | 0 |

Desglose por conjunto de casos de prueba:

| Conjunto | Tests |
|---|---:|
| Apartado 6. Each use | 18 |
| Apartado 7. Pairwise | 30 |
| Apartado 8. Cobertura de decisiones | 8 |
| Apartado 9. MC/DC | 25 |
| **Total** | **81** |

## Cobertura de JaCoCo

Informe: `target/site/jacoco/jacoco.csv`

| Métrica | Cubierto | Total | Porcentaje |
|---|---:|---:|---:|
| Líneas | 15 | 15 | 100 % |
| Ramas | 46 | 46 | 100 % |
| Instrucciones | 104 | 104 | 100 % |
| Complejidad | 25 | 25 | 100 % |
| Métodos | 2 | 2 | 100 % |

El umbral exigido del 80 % de líneas y de ramas se cumple, por lo que
`mvn clean verify` finaliza con **BUILD SUCCESS**.
