import static java.lang.IO.*;

public class Menu {
    public static void main(String[] args) {

        int op = Integer.parseInt(readln("1-Op1 2-Op2 3-Op3 4-Sair: "));

        if (op == 1) print("Voce selecionou a opcao 1");
        else if (op == 2) print("Voce selecionou a opcao 2");
        else if (op == 3) print("Voce selecionou a opcao 3");
        else if (op == 4) print("Voce selecionou sair");
        else print("Opcao invalida!!!");

        print("\nFim do programa!");
    }
}