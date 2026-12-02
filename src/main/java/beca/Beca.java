/**
 * Paso 1 Implementacion (Alvaro/Marcelino)
 */

package beca;

/**
 * Logica de negocio para determinar la tipologia de beca de un estudiante.
 *
 * <p>Las reglas pueden solaparse. Para que el resultado sea unico se aplica
 * este orden de prelacion: Inclusion, Excelencia, Residencia y Familia
 * Numerosa.</p>
 */
public class Beca {

    public static final String EXCELENCIA = "Beca de Excelencia";
    public static final String RESIDENCIA = "Beca de Residencia";
    public static final String FAMILIA_NUMEROSA = "Beca de Familia Numerosa";
    public static final String INCLUSION = "Beca de Inclusion";
    public static final String SIN_BECA = "Sin Beca";
    public static final String ERROR = "error";

    private Beca() {
        // Clase de utilidad: no se instancia.
    }

    /**
     * Determina la beca mas adecuada para un estudiante.
     *
     * @param notaMedia         nota media del expediente, entre 0 y 10
     * @param rentaFamiliar     renta familiar anual en euros, mayor o igual que 0
     * @param distanciaCampus   distancia al campus en kilometros, mayor o igual que 0
     * @param gradoDiscapacidad grado de discapacidad acreditado, entre 0 y 100
     * @param numeroHermanos    numero de hermanos, mayor o igual que 0
     * @return la tipologia de beca, o {@link #ERROR} si los datos no son validos
     */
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

        // Orden de prelacion para resolver los solapamientos entre reglas.
        if (gradoDiscapacidad >= 33.0 && notaMedia >= 5.0) {
            return INCLUSION;
        }
        if (notaMedia >= 8.5 && rentaFamiliar < 30_000.0) {
            return EXCELENCIA;
        }
        if (notaMedia >= 6.5 && notaMedia < 8.5
                && rentaFamiliar < 20_000.0
                && distanciaCampus > 50.0) {
            return RESIDENCIA;
        }
        if (notaMedia >= 5.0 && rentaFamiliar < 15_000.0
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
