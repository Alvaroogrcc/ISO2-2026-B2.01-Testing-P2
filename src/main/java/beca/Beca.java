/**
 * Paso 1 Implementacion (Alvaro/Marcelino)
 */

package beca;

public class Beca {

    public static final String EXCELENCIA = "Beca de Excelencia";
    public static final String RESIDENCIA = "Beca de Residencia";
    public static final String FAMILIA_NUMEROSA = "Beca de Familia Numerosa";
    public static final String INCLUSION = "Beca de Inclusion";
    public static final String SIN_BECA = "Sin Beca";
    public static final String ERROR = "error";

    private Beca() {
     
    }

    public static String determinarBeca(
            double notaMedia,
            double rentaFamiliar,
            double distanciaCampus,
            double gradoDiscapacidad,
            int numeroHermanos) {

        if (!datosValidos(notaMedia, rentaFamiliar, distanciaCampus,
                gradoDiscapacidad, numeroHermanos)) {
            return ERROR;
        }

        if (gradoDiscapacidad >= 33.0 && notaMedia >= 5.0) {
            return INCLUSION;
        }
        if (notaMedia >= 8.5 && rentaFamiliar < 30000.0) {
            return EXCELENCIA;
        }
        if (notaMedia >= 6.5 && notaMedia < 8.5
                && rentaFamiliar < 20000.0
                && distanciaCampus > 50.0) {
            return RESIDENCIA;
        }
        if (notaMedia >= 5.0 && rentaFamiliar < 15000.0
                && numeroHermanos >= 3) {
            return FAMILIA_NUMEROSA;
        }
        return SIN_BECA;
    }

    private static boolean datosValidos(
            double notaMedia,
            double rentaFamiliar,
            double distanciaCampus,
            double gradoDiscapacidad,
            int numeroHermanos) {

        return Double.isFinite(notaMedia)
                && notaMedia >= 0.0
                && notaMedia <= 10.0
                && Double.isFinite(rentaFamiliar)
                && rentaFamiliar >= 0.0
                && Double.isFinite(distanciaCampus)
                && distanciaCampus >= 0.0
                && Double.isFinite(gradoDiscapacidad)
                && gradoDiscapacidad >= 0.0
                && gradoDiscapacidad <= 100.0
                && numeroHermanos >= 0;
    }
}
