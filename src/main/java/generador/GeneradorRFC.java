package generador;

public class GeneradorRFC {

    public String generar(String paterno, String materno, String nombre, int anio, int mes, int dia) {
        if (paterno == null || paterno.isEmpty() || nombre == null || nombre.isEmpty()) {
            return "Datos incompletos";
        }

        paterno = paterno.toUpperCase().trim();
        materno = (materno == null) ? "" : materno.toUpperCase().trim();
        nombre = nombre.toUpperCase().trim();

        StringBuilder rfc = new StringBuilder();

        // Regla 1: Primera letra del apellido paterno
        rfc.append(paterno.charAt(0));

        // Regla 2: Primera vocal interna del apellido paterno
        boolean vocalEncontrada = false;
        for (int i = 1; i < paterno.length(); i++) {
            char c = paterno.charAt(i);
            if (esVocal(c)) {
                rfc.append(c);
                vocalEncontrada = true;
                break;
            }
        }
        if (!vocalEncontrada) {
            rfc.append('X'); // Si no hay vocal, se usa 'X'
        }

        // Regla 3: Primera letra del apellido materno
        if (materno.isEmpty()) {
            rfc.append('X');
        } else {
            rfc.append(materno.charAt(0));
        }

        // Regla 4: Primera letra del nombre
        rfc.append(nombre.charAt(0));

        // Regla 5: Fecha de nacimiento (AAMMDD)
        String anioStr = String.valueOf(anio);
        rfc.append(anioStr.substring(anioStr.length() - 2));

        // Mes y día con dos dígitos
        rfc.append(String.format("%02d", mes));
        rfc.append(String.format("%02d", dia));

        return rfc.toString();
    }

    private boolean esVocal(char letra) {
        return "AEIOU".indexOf(letra) != -1;
    }
}
