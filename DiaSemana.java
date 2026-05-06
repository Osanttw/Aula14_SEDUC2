import static java.lang.IO.*;

public class DiaSemana {
    public static void main(String[] args) {

        int num = Integer.parseInt(readln("Digite: "));

        switch (num) {
            case 1: print("Domingo"); break;
            case 2: print("Segunda"); break;
            case 3: print("Terca"); break;
            case 4: print("Quarta"); break;
            case 5: print("Quinta"); break;
            case 6: print("Sexta"); break;
            case 7: print("Sabado"); break;
            default: print("Opcao invalida!");
        }
    }
}