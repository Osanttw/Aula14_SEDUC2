import static java.lang.IO.*;

public class residencia_social {
    public static void main(String[] args) {

        float consumo = Float.parseFloat(readln("Consumo: "));
        float valor = 0;

        if (consumo <= 10) {
            valor = 7.59f;
        } else if (consumo <= 20) {
            valor = consumo * 1.31f;
        } else if (consumo <= 30) {
            valor = consumo * 4.64f;
        } else if (consumo <= 50) {
            valor = consumo * 6.62f;
        } else {
            valor = consumo * 7.31f;
        }

        print("Valor: R$ " + valor);
    }
}