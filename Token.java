public class Token {

    private String token;
    private String type;
    String []  terminales = {"&&","==","/=","+",",",";",")","(","=","id","ent","cad","if","else","var","int","string","boolean","function","return","input","output","}","{","void"};

    public Token(String token, String type) {
        this.token = token;
        this.type = type;
    }
    public String getTerminalASintactico(){
        switch (token) {
            case "And":
                return "&&";
            case "IgualQue":
                return "==";
            case "AsignacionConDivision":
                return "/=";
            case "Suma":
                return "+";
            case "Coma":
                return ",";
            case "PuntoComa":
                return ";";
            case "ParentesisDeCierre":
                return ")";
            case "ParentesisDeApertura":
                return "(";
            case "Asignacion":
                return "=";
            case "Identificador":
                return "id";
            case "ConstanteEntera":
                return "ent";
            case "Cadena":
                return "cad";
            case "CodigoIf":
                return "if";
            case "CodigoElse":
                return "else";
            case "CodigoVar":
                return "var";
            case "CodigoInt":
                return "int";
            case "CodigoString":
                return "string";
            case "CodigoBulean":
                return "boolean";
            case "CodigoFunction":
                return "function";
            case "CodigoReturn":
                return "return";
            case "CodigoInput":
                return "input";
            case "CodigoOutput":
                return "output";
            case "LlaveDeCierre":
                return "}";
            case "LlaveDeApertura":
                return "{";
            case "CodigoVoid":
                return "void";
            case "saltodelinea":
                return "salto";
            default:
                return token;
        }
    }

    public String getToken() {
        return token;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return "<" + token + ',' + type +'>';
    }
}