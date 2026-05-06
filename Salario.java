import static java.lang.IO.*;

public class Salario {
    public static void main(String[] args) {

        float s = Float.parseFloat(readln("Salario: "));
        float p;

        if (s <= 1000) p = 20;
        else if (s <= 1700) p = 15;
        else if (s <= 2300) p = 10;
        else p = 5;

        float a = s * p / 100;
        float n = s + a;

        print("Aumento: " + p + "%\n");
        print("Novo: " + n);
    }
}
