package mx.edu.tesoem.g7s12.p_spinner;

import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Pattern;

final class FiltroPokedex {
    private static final int[] LAST = {151, 251, 386, 493, 649, 721, 809, 905, 1025};
    private static final Pattern MARCAS = Pattern.compile("\\p{M}+");
    private static final Pattern SIGNOS = Pattern.compile("[^\\p{L}\\p{N}]+");
    private static final Pattern NUMERO = Pattern.compile("#?\\s*[0-9]+");

    private FiltroPokedex() {}

    static int generacion(int numero) {
        for (int i = 0; i < LAST.length; i++) {
            if (numero <= LAST[i]) {
                return i + 1;
            }
        }
        return 0;
    }

    static String normalizar(String texto) {
        String base = Normalizer.normalize(texto, Normalizer.Form.NFD);
        base = MARCAS.matcher(base).replaceAll("").toLowerCase(Locale.ROOT);
        return SIGNOS.matcher(base).replaceAll("");
    }

    static boolean coincide(Pokemon pokemon, String consulta, int generacion) {
        if (generacion != 0 && generacion(pokemon.getNumero()) != generacion) {
            return false;
        }
        String texto = consulta.trim();
        if (texto.isEmpty()) {
            return true;
        }
        if (NUMERO.matcher(texto).matches()) {
            String numero = texto.replaceFirst("^#?\\s*0*(?=[0-9])", "");
            return String.valueOf(pokemon.getNumero()).equals(numero);
        }
        String normalizada = normalizar(texto);
        return !normalizada.isEmpty() && normalizar(pokemon.getNombre()).contains(normalizada);
    }
}