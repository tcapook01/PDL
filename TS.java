import java.util.HashMap;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class TS {
    private HashMap<String, simbolo> tablaGlobal;
    private HashMap<String, simbolo> tablaLocal;
    private boolean enAmbitoLocal;
    private int posTSGlobal = 0; // Contador único para posiciones

    public TS() {
        tablaGlobal = new HashMap<>();
        tablaLocal = null; // Se crea al entrar en ámbito local
        enAmbitoLocal = false;
    }

    // Entra en un nuevo ámbito local (ej.: 'function' o '{')
    public void entrarAmbito() {
        if (!enAmbitoLocal) {
            tablaLocal = new HashMap<>();
            enAmbitoLocal = true;
        }
    }

    // Sale de un ámbito local (ej.: '}')
    public void salirAmbito() {
        if (enAmbitoLocal) {
            tablaLocal = null;
            enAmbitoLocal = false;
        }
    }

    // Inserta un símbolo en el ámbito actual
    public int insertar(String lexema, String tipo, String clase, String valor) {
        HashMap<String, simbolo> tablaActual = enAmbitoLocal ? tablaLocal : tablaGlobal;
        if (tablaActual.containsKey(lexema)) {
            return -1; // Ya existe, error o actualización
        }
        int posTS = posTSGlobal++;
        simbolo s = new simbolo(lexema, tipo, posTS);
        tablaActual.put(lexema, s);
        return posTS;
    }

    // Busca un símbolo (primero local, luego global)
    public simbolo buscar(String lexema) {
        if (enAmbitoLocal && tablaLocal != null) {
            simbolo s = tablaLocal.get(lexema);
            if (s != null) return s;
        }
        return tablaGlobal.get(lexema);
    }

    // Obtiene posTS de un símbolo
    public int getPosTS(String lexema) {
        simbolo s = buscar(lexema);
        return s != null ? s.posTS : -1;
    }

    // Volcado para fichero ts.txt
    public void escribirTS(String rutaTs) throws IOException {
        BufferedWriter escritor = new BufferedWriter(new FileWriter(rutaTs, true));
        escritor.write("Ámbito Global:\n");
        for (simbolo s : tablaGlobal.values()) {
            escritor.write(s.toString() + "\n");
        }
        if (enAmbitoLocal && tablaLocal != null) {
            escritor.write("Ámbito Local:\n");
            for (simbolo s : tablaLocal.values()) {
                escritor.write(s.toString() + "\n");
            }
        }
        escritor.close();
    }
}