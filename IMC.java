import static java.lang.IO.*;

public class IMC {
    public static void main(String[] args) {

        float peso = Float.parseFloat(readln("Peso: "));
        float altura = Float.parseFloat(readln("Altura: "));

        float imc = peso / (altura * altura);

        print("IMC: " + imc + "\n");

        if (imc < 16) print("Magreza grave");
        else if (imc < 17) print("Magreza moderada");
        else if (imc < 18.5) print("Magreza leve");
        else if (imc < 25) print("Saudavel");
        else if (imc < 30) print("Sobrepeso");
        else if (imc < 35) print("Obesidade I");
        else if (imc < 40) print("Obesidade II");
        else print("Obesidade III");
    }
}