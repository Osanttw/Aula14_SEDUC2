import static java.lang.IO.*;

public class comercio_industria {
    public static void main(String[] args) {

        float consumo = Float.parseFloat(readln("Consumo: "));
        float valor = 0;

        if (consumo <= 10) {
            valor = 44.95f;
        } else if (consumo <= 20) {
            valor = consumo * 8.75f;
        } else if (consumo <= 50) {
            valor = consumo * 16.76f;
        } else {
            valor = consumo * 17.46f;
        }

        print("Valor: R$ " + valor);
    }
}