package mx.edu.tesoem.g7s12.p_spinner;

import android.util.AtomicFile;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

final class CatalogoCache {
    private static final long VIGENCIA_MS = 24 * 60 * 60 * 1000L;
    private static final int TOTAL_NACIONAL = 1025;
    private final AtomicFile archivo;

    CatalogoCache(File directorio) {
        archivo = new AtomicFile(new File(directorio, "pokedex-v1.json"));
    }

    static final class Copia {
        final List<Pokemon> lista;
        final long fecha;

        Copia(List<Pokemon> lista, long fecha) {
            this.lista = lista;
            this.fecha = fecha;
        }

        boolean vigente() {
            long edad = System.currentTimeMillis() - fecha;
            return edad >= 0 && edad < VIGENCIA_MS;
        }
    }

    Copia leer() throws IOException, JSONException {
        JSONObject json = new JSONObject(new String(archivo.readFully(), StandardCharsets.UTF_8));
        JSONArray filas = json.getJSONArray("pokemon");
        List<Pokemon> lista = new ArrayList<>(filas.length());
        for (int i = 0; i < filas.length(); i++) {
            JSONObject fila = filas.getJSONObject(i);
            JSONArray tiposJson = fila.getJSONArray("tipos");
            List<String> tipos = new ArrayList<>();
            for (int n = 0; n < tiposJson.length(); n++) {
                tipos.add(tiposJson.getString(n));
            }
            lista.add(new Pokemon(fila.getInt("numero"), fila.getString("nombre"), tipos));
        }
        validar(lista);
        long fecha = json.getLong("fecha");
        if (fecha <= 0) {
            throw new IOException("Fecha de caché inválida");
        }
        return new Copia(lista, fecha);
    }

    static void validar(List<Pokemon> lista) throws IOException {
        if (lista.size() < TOTAL_NACIONAL) {
            throw new IOException("WikiDex devolvió un catálogo incompleto");
        }
        for (int i = 0; i < lista.size(); i++) {
            Pokemon pokemon = lista.get(i);
            if (pokemon.getNumero() != i + 1 || pokemon.getNombre().trim().isEmpty()) {
                throw new IOException("El catálogo contiene un registro inválido");
            }
        }
    }

    void guardar(Copia copia) throws IOException, JSONException {
        validar(copia.lista);
        JSONArray filas = new JSONArray();
        for (Pokemon pokemon : copia.lista) {
            filas.put(new JSONObject().put("numero", pokemon.getNumero())
                    .put("nombre", pokemon.getNombre())
                    .put("tipos", new JSONArray(pokemon.getTipos())));
        }
        byte[] datos = new JSONObject().put("fecha", copia.fecha).put("pokemon", filas)
                .toString().getBytes(StandardCharsets.UTF_8);

        FileOutputStream salida = archivo.startWrite();
        try {
            salida.write(datos);
            archivo.finishWrite(salida);
        } catch (IOException error) {
            archivo.failWrite(salida);
            throw error;
        }
    }
}