public class simbolo {
    public String lexema;
    public String tipo;
    int posTS;

    public simbolo(String lexema, String tipo, int posTS) {
        this.lexema = lexema;
        this.tipo = tipo;

        this.posTS = posTS;
    }

    @Override
    public String toString() {
        return "Lexema: " + lexema + ", Tipo: " + tipo + ", PosTS: " + posTS;
    }
}