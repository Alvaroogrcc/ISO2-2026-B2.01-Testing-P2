package beca;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Implementacion JUnit Paso 3 (Victor/Juan)
 *
 * Implementa los conjuntos de casos de prueba disenados en DisenoPruebas.md
 * (Paso 2, Raul/Abraham): each use, pairwise, cobertura de decisiones y MC/DC.
 *
 * Columnas de cada caso: notaMedia, rentaFamiliar, distanciaCampus,
 * gradoDiscapacidad, numeroHermanos, resultado esperado.
 * NaN e Infinity son los valores que el diseno escribe como NaN y +∞.
 */
class BecaTest {

    /** Ejecuta la unidad de prueba con los cinco datos de entrada. */
    private static String ejecutar(double notaMedia, double rentaFamiliar,
            double distanciaCampus, double gradoDiscapacidad, int numeroHermanos) {
        return Beca.determinarBeca(notaMedia, rentaFamiliar, distanciaCampus,
                gradoDiscapacidad, numeroHermanos);
    }

    @Nested
    @DisplayName("Apartado 6. Each use (18 casos)")
    class EachUse {

        @ParameterizedTest(name = "caso {index}: nota={0}, renta={1}, dist={2}, disc={3}, herm={4} -> {5}")
        @CsvSource({
            "-1, 5000, 25, 10, 1, error",
            "-0.1, 5000, 25, 10, 1, error",
            "0, 17000, 100, 50, 5, Sin Beca",
            "2, 25000, 25, 10, 1, Sin Beca",
            "4.9, 40000, 100, 50, 5, Sin Beca",
            "5, 10000, 10, 10, 3, Beca de Familia Numerosa",
            "5.5, 16000, 100, 10, 1, Sin Beca",
            "6.4, 19000, 100, 10, 5, Sin Beca",
            "6.5, 19999, 100, 10, 1, Beca de Residencia",
            "7.5, 20000, 100, 10, 5, Sin Beca",
            "8.4, 25000, 100, 10, 1, Sin Beca",
            "8.5, 29999, 25, 10, 5, Beca de Excelencia",
            "9.5, 30000, 100, 50, 1, Beca de Inclusion",
            "10, 30000, 25, 10, 5, Sin Beca",
            "10.1, 5000, 25, 10, 1, error",
            "11, 5000, 25, 10, 1, error",
            "NaN, 5000, 25, 10, 1, error",
            "Infinity, 5000, 25, 10, 1, error"
        })
        void casosEachUse(double notaMedia, double rentaFamiliar, double distanciaCampus,
                double gradoDiscapacidad, int numeroHermanos, String esperado) {
            assertEquals(esperado, ejecutar(notaMedia, rentaFamiliar, distanciaCampus,
                    gradoDiscapacidad, numeroHermanos));
        }
    }

    @Nested
    @DisplayName("Apartado 7. Pairwise (30 casos)")
    class Pairwise {

        @ParameterizedTest(name = "caso {index}: nota={0}, renta={1}, dist={2}, disc={3}, herm={4} -> {5}")
        @CsvSource({
            "-1, -1000, -5, 150, -2, error",
            "-1, 5000, 25, 10, 1, error",
            "-1, 17000, 100, 50, 5, error",
            "-1, 25000, -5, -5, -2, error",
            "-1, 40000, 25, 10, 1, error",
            "2, -1000, 100, 150, 5, error",
            "2, 5000, 25, -5, -2, error",
            "2, 17000, 100, 10, 5, Sin Beca",
            "2, 25000, 25, 50, 1, Sin Beca",
            "2, 40000, 100, 10, 5, Sin Beca",
            "5.5, -1000, 25, 50, 1, error",
            "5.5, 5000, 100, 10, 5, Beca de Familia Numerosa",
            "5.5, 17000, 25, 50, 1, Beca de Inclusion",
            "5.5, 25000, 100, 10, 5, Sin Beca",
            "5.5, 40000, 25, 50, 1, Beca de Inclusion",
            "7.5, -1000, 100, 10, 5, error",
            "7.5, 5000, 25, 50, 1, Beca de Inclusion",
            "7.5, 17000, 100, 10, 5, Beca de Residencia",
            "7.5, 25000, 25, 50, 1, Beca de Inclusion",
            "7.5, 40000, 100, 10, 5, Sin Beca",
            "9.5, -1000, 25, 10, 1, error",
            "9.5, 5000, 100, 50, 5, Beca de Inclusion",
            "9.5, 17000, 25, 10, 1, Beca de Excelencia",
            "9.5, 25000, 100, 10, 5, Beca de Excelencia",
            "9.5, 40000, 25, 50, 1, Beca de Inclusion",
            "11, -1000, 100, 150, -2, error",
            "11, 5000, 25, 10, 5, error",
            "11, 17000, 100, 50, 1, error",
            "11, 25000, -5, -5, -2, error",
            "11, 40000, 25, 10, 5, error"
        })
        void casosPairwise(double notaMedia, double rentaFamiliar, double distanciaCampus,
                double gradoDiscapacidad, int numeroHermanos, String esperado) {
            assertEquals(esperado, ejecutar(notaMedia, rentaFamiliar, distanciaCampus,
                    gradoDiscapacidad, numeroHermanos));
        }
    }

    @Nested
    @DisplayName("Apartado 8. Cobertura de decisiones (8 casos)")
    class Decisiones {

        @ParameterizedTest(name = "caso {index}: nota={0}, renta={1}, dist={2}, disc={3}, herm={4} -> {5}")
        @CsvSource({
            "-1, 5000, 25, 10, 1, error",
            "6, 10000, 10, 50, 1, Beca de Inclusion",
            "9, 25000, 10, 10, 1, Beca de Excelencia",
            "7, 15000, 60, 10, 1, Beca de Residencia",
            "5.5, 10000, 10, 10, 4, Beca de Familia Numerosa",
            "2, 25000, 10, 10, 0, Sin Beca",
            "9.5, 5000, 10, 50, 1, Beca de Inclusion",
            "9, 10000, 10, 10, 5, Beca de Excelencia"
        })
        void casosDecisiones(double notaMedia, double rentaFamiliar, double distanciaCampus,
                double gradoDiscapacidad, int numeroHermanos, String esperado) {
            assertEquals(esperado, ejecutar(notaMedia, rentaFamiliar, distanciaCampus,
                    gradoDiscapacidad, numeroHermanos));
        }
    }

    @Nested
    @DisplayName("Apartado 9. MC/DC (25 casos)")
    class Mcdc {

        @ParameterizedTest(name = "caso {index}: nota={0}, renta={1}, dist={2}, disc={3}, herm={4} -> {5}")
        @CsvSource({
            "NaN, 5000, 25, 10, 1, error",
            "-1, 5000, 25, 10, 1, error",
            "11, 5000, 25, 10, 1, error",
            "5, Infinity, 25, 10, 1, error",
            "5, -1, 25, 10, 1, error",
            "5, 5000, NaN, 10, 1, error",
            "5, 5000, -1, 10, 1, error",
            "5, 5000, 25, NaN, 1, error",
            "5, 5000, 25, -1, 1, error",
            "5, 5000, 25, 101, 1, error",
            "5, 5000, 25, 10, -1, error",
            "6, 10000, 10, 50, 1, Beca de Inclusion",
            "6, 10000, 10, 10, 1, Sin Beca",
            "2, 10000, 10, 33, 1, Sin Beca",
            "9, 25000, 10, 10, 1, Beca de Excelencia",
            "9, 30000, 10, 10, 1, Sin Beca",
            "8.4, 25000, 10, 10, 1, Sin Beca",
            "7, 15000, 60, 10, 1, Beca de Residencia",
            "7, 20000, 60, 10, 1, Sin Beca",
            "7, 15000, 50, 10, 1, Sin Beca",
            "6, 15000, 60, 10, 1, Sin Beca",
            "5.5, 10000, 10, 10, 3, Beca de Familia Numerosa",
            "5.5, 10000, 10, 10, 1, Sin Beca",
            "5.5, 15000, 10, 10, 3, Sin Beca",
            "4, 10000, 10, 10, 3, Sin Beca"
        })
        void casosMcdc(double notaMedia, double rentaFamiliar, double distanciaCampus,
                double gradoDiscapacidad, int numeroHermanos, String esperado) {
            assertEquals(esperado, ejecutar(notaMedia, rentaFamiliar, distanciaCampus,
                    gradoDiscapacidad, numeroHermanos));
        }
    }
}
