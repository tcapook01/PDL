import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedList;


public class AnalizadorLexico {
    String rutaTokens;
    String rutaErrores;
    String rutaTs;

    private BufferedReader lector;
    private BufferedWriter escritorTokens;
    private BufferedWriter escritorLexemas;
    private BufferedWriter escritorErrores;
    
    private Integer valor = 0;
    private char car;
    public static final int MAX_INT = 32767;
    public static final String FIN_FICH = "$";
    public static final char EOF = '\u001a';
    public boolean leido = true;
    public HashMap<String,String> palabrasReservadas;
    public LinkedList<String> tablaSimbolos;
    public LinkedList<Token> tokensSintacico;
    public LinkedList<Token> tokens;
    public int cont;

    public AnalizadorLexico(String ruta, String rutaEscritorTokens, String rutaEscritorLexemas ,String rutaEscritorErrores) throws IOException{
        lector = new BufferedReader (new FileReader(ruta));
        cont = 1;
        escritorTokens = new BufferedWriter(new FileWriter(rutaEscritorTokens));
        escritorLexemas = new BufferedWriter(new FileWriter(rutaEscritorLexemas));
        escritorErrores = new BufferedWriter(new FileWriter(rutaEscritorErrores));
        palabrasReservadas = new HashMap<String,String>();
        tablaSimbolos = new LinkedList<String>();
        tokens = new LinkedList<Token>();
        tokensSintacico = new LinkedList<Token>();
        this.rutaTokens = rutaEscritorTokens;
        this.rutaErrores = rutaEscritorErrores;
        this.rutaTs = rutaEscritorLexemas;
        initPalabrasReservadas();
    }

    private void initPalabrasReservadas() {
        palabrasReservadas.put("if", "CodigoIf");
        palabrasReservadas.put("else", "CodigoElse");
        palabrasReservadas.put("int", "CodigoInt");
        palabrasReservadas.put("boolean", "CodigoBulean");
        palabrasReservadas.put("function", "CodigoFunction");
        palabrasReservadas.put("input", "CodigoInput");
        palabrasReservadas.put("output", "CodigoOutput");
        palabrasReservadas.put("return", "CodigoReturn");
        palabrasReservadas.put("string", "CodigoString");
        palabrasReservadas.put("var", "CodigoVar");
        palabrasReservadas.put("void", "CodigoVoid");
    }

    public void leer() throws IOException{
        if(!leido){
            
            leido = true;
            return;
        }
        car = (char) lector.read();
        if(car == '\n'){cont++;}
    
    }
    private static boolean esDigito(char c){
        return (int)c >= 48 && (int)c <= 57;
    }
    private static boolean esLetra(char c){
        int valueC = (int)c;
        return (valueC >= 65 && valueC <= 90)||(valueC >= 97 && valueC <= 122);
    }
    public void almacenarTokens() throws IOException{
        Token token;
        leer();
        while( (int)car > -1 && (int)car <= 255){
            token = GenToken();

            if(token != null && !token.getToken().equals("error") && !token.getToken().equals(FIN_FICH)){
                tokens.add(token);
                tokensSintacico.add(token);
                //System.out.println(token.toString());
            }
            if(token.getToken().equals("error")){
                break;
            }
            leer();
            
        }
        //System.out.println("lectura finalizada.");
    }
    

    public Token GenToken() throws IOException{
        String lexema = "";
        valor = 0;
        Token token = null;
        switch(car){
            case ' ':
                leer();
                return GenToken();
            case '\n':
                leer();
                tokensSintacico.add(new Token ("saltodelinea", ""));
                return GenToken();
            case '\t': 
                leer();
                return GenToken();
            case '\0':
                leer();
                return GenToken();
            case '\r':
                leer();
                return GenToken();
            case '(': 
            //Modificado. Antes: return new Token("ParentesisDeApertura", "");
                token = new Token("Pabrir", "");
                escribirTokens(token);
                return token;
            //
            case ')':
            //Modificado. Antes: return new Token("ParentesisDeCierre", "");
                token = new Token("Pcerrar", "");
                escribirTokens(token);
                return token;
            //
            case '{':
            //Modificado. Antes: return new Token("LlaveDeApertura", "");
                token = new Token("LlaAbrir", "");
                escribirTokens(token);
                return token;
            //
            case '}':
            //Modificado. Antes: return new Token("LlaveDeCierre", "");
                token = new Token("LlaCerrar", "");
                escribirTokens(token);
                return token;
            //
                
            case '+':
            //Modificado. Antes: return new Token("Suma", "");
                token = new Token("Suma", "");
                escribirTokens(token);
                return token;
            //
                
            case ',': 
            //Modificado. Antes: return new Token("Coma", "");
                token = new Token("Coma", "");
                escribirTokens(token);
                return token;
            //
            case ';': 
            //Modificado. Antes: return new Token("PuntoComa", "");
                token = new Token("PuntoComa", "");
                escribirTokens(token);
                return token;
            //
            case '=':
                leer();
                if(car == '='){
                    token = new Token("IgualQue", "");
                    escribirTokens(token);
                    return token;
                    
                }
                else{
                    leido = false;
                    token = new Token("Asignacion", "");
                    escribirTokens(token);
                    return token;
                }
            case '|':
                leer();
                if(car == '|'){
                    token = new Token("Or", "");
                    escribirTokens(token);
                    return token;
                }
                else{
                    escribirErrores(cont + " Error léxico: Caracter no valido\n");
                    System.out.println("Error léxico: Caracter no valido");
                    return new Token("error", "");
                }
                case '\'':
                    lexema += '\'';
                leer();
                int contador =0;
                while(car != '\''){
                    lexema += car;
                    contador++;
                    leer();
                }
                lexema += car;
                if(contador>64  ){
                    escribirErrores(cont + " Error léxico: Cadena demasiado larga\n");
                    System.out.println("Error léxico: Cadena demasiado larga");
                    //revisar gestion de errores, supongo que fin de ejeccucion, hasta entonces por ahora la ejec sigue
                    return new Token("error", "");
                }
                token = new Token("Cadena", lexema);
                escribirTokens(token);
                return token;
            case '/':
                leer();
                if(car == '/'){
                    leer();
                    while(car != EOF && car != '\n' && ((int)car > -1 && (int)car <= 255)){
                        leer();
                        System.out.println("caracter: " + car);
                    }
                    leer();
                    tokensSintacico.add(new Token ("saltodelinea", ""));
                    return GenToken();
                    
                }
                else {
                    escribirErrores(cont + " Error léxico: Caracter no valido\n");
                    System.out.println("Error léxico: Carácter no válido");
                    return new Token("error", "");
                }           
            case '-':
                leer();
                if(car == '-'){
                    token = new Token("Decremento", "");
                    escribirTokens(token);
                    return token;
                }
                else{
                    escribirErrores(cont + " Error léxico: Caracter no valido\n");
                    System.out.println("Error léxico: Caracter no valido");
                    return new Token("error", "");
                }
            


        }
            boolean esDouble = false;
            boolean esDigito = false;
            Double valorFloat = 0.0;
            if (esDigito(car)){
            while(esDigito(car)){
                int c = Character.getNumericValue(car);
                valor = valor * 10 + c;
                leer();
                esDigito = true;
                
            }
            System.out.println("caracter: " +  car);
            if(car == '.'){
                esDouble = true;
                System.out.println("valor entero: " + valor);
                valorFloat = (double) valor;
                System.out.println("Valor float parte entera: " + valorFloat);
                int ndecimales = 0;
                leer();
                while(esDigito(car)){
                    ndecimales++;
                    int c = Character.getNumericValue(car);
                    valorFloat = valorFloat + c * Math.pow(10, -ndecimales);
                    leer();
                }
                if(!esDigito(car) && ndecimales == 0){
                    leer();
                    escribirErrores(cont + " Error léxico: Formato de número real incorrecto\n");
                    System.out.println("Error léxico: Formato de número real incorrecto");
                    return new Token("error", "");
                }
            }}
            if(!esDouble && valor <= 32767 && valor >= -32767 && esDigito){
                leido = false;
                token = new Token("entero", String.valueOf(valor));
                escribirTokens(token);
                return token;
            }
            else if(esDouble && valorFloat > 117549436.0 && valorFloat < -117549437.0){
                leer();
                escribirErrores(cont + " Error léxico: Real demasiado grande\n");
                System.out.println("Error léxico: Real demasiado grande");
                return new Token("error", "");
            }
            else if(esDouble && esDigito){
                leido = false;
                token = new Token("real", String.valueOf(valorFloat));
                escribirTokens(token);
                return token;
            }
            else if(esDigito && !esDouble){
                leer();
                escribirErrores(cont + " Error léxico: Entero demasiado grande\n");
                System.out.println("Error léxico: Entero demasiado grande");
                return new Token("error", "");
            }

            if(esLetra(car)){
                lexema += car;
                
                leer();
                while(esLetra(car) || esDigito(car) || car == '_'){
                    lexema += car;
                    leer();
                }
                leido = false;
                if(palabrasReservadas.containsKey(lexema)){
                    token = new Token(palabrasReservadas.get(lexema), "");
                    escribirTokens(token);
                    return token;
                }
                else{
                    int i = tablaSimbolos.indexOf(lexema);
                    if(i== -1){
                        i = tablaSimbolos.size();
                        tablaSimbolos.add(lexema);
                        escribirTablaSimbolos(lexema);
                    }
                    token = new Token("Identificador", String.valueOf(i));
                    escribirTokens(token);
                    return token;
                }


            }
            
            if(!((int)car > -1 && (int)car <= 255)){
                return new Token(FIN_FICH, "");
            }
            

        
        escribirErrores(cont + " Error léxico: Caracter incorrecto, causado por el caracter: " + car + "\n");
        System.out.println("Error léxico:  Caracter incorrecto, causado por el caracter: " + car);
        return new Token("error", "");
    }
    public void escribirTokens(Token token) throws IOException{
            try{
                if(escritorTokens != null){
                    escritorTokens.close();
                }
                escritorTokens = new BufferedWriter(new FileWriter(rutaTokens, true));
                this.escritorTokens.write(token.toString() + "\n");
                escritorTokens.close();
        } catch (IOException e) {
            System.out.println("Ocurrió un error al escribir en el archivo.");
            e.printStackTrace();
        }
    }
    public void escribirErrores(String error) throws IOException{
        try{
            if(escritorErrores != null){
                escritorErrores.close();
            }
            escritorErrores = new BufferedWriter(new FileWriter(rutaErrores, true));
            this.escritorErrores.write(error + "\n");
            escritorErrores.close();
        } catch (IOException e) {
            System.out.println("Ocurrió un error al escribir en el archivo de errores.");
            e.printStackTrace();
        }

    }
    public void escribirTablaSimbolos(String lexema) throws IOException{
        try{
            if(escritorLexemas != null){
                escritorLexemas.close();
            }
            escritorLexemas = new BufferedWriter(new FileWriter(rutaTs, true));
            this.escritorLexemas.write(" * LEXEMA : '" + lexema + "' \n");
            escritorLexemas.close();
        } catch (IOException e) {
            escritorErrores.write("Ocurrió un error al escribir en el archivo ts.\n");
            System.out.println("Ocurrió un error al escribir en el archivo ts.");
            e.printStackTrace();
        }
    }
    public void cerrarArchivos() throws IOException {
        try {
            if (escritorTokens != null) {
                escritorTokens.close();
                //System.out.println("BufferedWriter de Tokens cerrado.");
            }
            if (escritorLexemas != null) {
                escritorLexemas.close();
                //System.out.println("BufferedWriter de Lexemas cerrado.");
            }
            if (escritorErrores != null) {
                escritorErrores.close();
                //System.out.println("BufferedWriter de Errores cerrado.");
            }
            if (lector != null) {
                lector.close();
                //System.out.println("BufferedReader cerrado.");
            }
        } catch (IOException e) {
            if (escritorErrores != null)
                escritorErrores.write("Ocurrió un error al cerrar los archivos.");
            System.out.println("Ocurrió un error al cerrar los archivos.");
            e.printStackTrace();
        }
    }
    public static void main(String[] args) throws IOException {
    AnalizadorLexico analizadorLexico = new AnalizadorLexico("/Users/tomas.caporale/Desktop/PDL/PDL/test/t3.txt", "/Users/tomas.caporale/Desktop/PDL/PDL/tokens.txt", "/Users/tomas.caporale/Desktop/PDL/PDL/ts.txt" ,"/Users/tomas.caporale/Desktop/PDL/PDL/errores.txt");
        analizadorLexico.almacenarTokens();
        

        for(String lexema: analizadorLexico.tablaSimbolos){
            analizadorLexico.escribirTablaSimbolos(lexema);
        }
        analizadorLexico.cerrarArchivos();
        //System.out.println("Programa finalizado.");
        

    }
}