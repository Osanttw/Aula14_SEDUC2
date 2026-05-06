import static java.lang.IO.*;

public class Calc {
    public static void main(String[] args) {

        float a = Float.parseFloat(readln("A: "));
        float b = Float.parseFloat(readln("B: "));
        int op = Integer.parseInt(readln("1+ 2- 3* 4/ 5^: "));

        if (op == 1) print(a + b);
        else if (op == 2) print(a - b);
        else if (op == 3) print(a * b);
        else if (op == 4) print(a / b);
        else if (op == 5) print((float)Math.pow(a,b));
    }
}