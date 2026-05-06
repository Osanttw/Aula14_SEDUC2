import static java.lang.IO.*;

public class residencia_normal {
    public static void main(String[] args) {

        float consumo = Float.parseFloat(readln("Consumo: "));
        float valor = 0;

        if (consumo <= 10) {
            valor = 22.38f;
        } else if (consumo <= 20) {
            valor = consumo * 3.50f;
        } else if (consumo <= 50) {
            valor = consumo * 8.75f;
        } else {
            valor = consumo * 9.64f;
        }

        print("Valor: R$ " + valor);
    }
}