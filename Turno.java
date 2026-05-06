import static java.lang.IO.*;

public class Turno {
    public static void main(String[] args) {

        String t = readln("M/V/N: ");

        if (t.equals("M")) print("Bom dia");
        else if (t.equals("V")) print("Boa tarde");
        else if (t.equals("N")) print("Boa noite");
        else print("Valor invalido");
    }
}