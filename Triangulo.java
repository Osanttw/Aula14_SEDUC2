import static java.lang.IO.*;

public class Triangulo {
    public static void main(String[] args) {

        float a = Float.parseFloat(readln("A: "));
        float b = Float.parseFloat(readln("B: "));
        float c = Float.parseFloat(readln("C: "));

        if (a + b > c && a + c > b && b + c > a) {

            if (a == b && b == c)
                print("Equilatero");
            else if (a == b || a == c || b == c)
                print("Isosceles");
            else
                print("Escaleno");

        } else {
            print("Nao forma triangulo");
        }
    }
}