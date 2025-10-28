import java.util.Scanner;
public class IMC {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        char sexo;
        double IMC;

        System.out.println("Informe o nome da pessoa: ");
        String nome = teclado.nextLine();

        System.out.println("Informe o peso da pessoa em KG: ");
        double peso = teclado.nextDouble();

        System.out.println("Informe a altura da pessoa em CM: ");
        double altura = teclado.nextDouble();
        
        System.out.println("Informe o sexo da pessoa (M/F): ");
        sexo = teclado.next().charAt(0);

        altura = altura / 100;

        IMC = peso / (altura * altura);

        System.out.printf("O IMC de %s é %.2f%n", nome, IMC);

        if (sexo == 'm' || sexo == 'M'){
            if (IMC < 20.7) {
                System.out.println("abaixo do peso");
            }
            else if (IMC >= 20.7  && IMC < 26.4) {
                System.out.println("no peso normal");
            }
            else if (IMC >= 26.4  && IMC < 27.8) {
                System.out.println("marginalmente acima do peso");
            }
            else if (IMC >= 27.8  && IMC < 31.1){
                System.out.println("acima do peso ideal");
            }
            else{
                System.out.println("Obeso");
            }
        }
        else if (sexo == 'f' || sexo == 'F'){
            if (IMC < 19.1) {
                System.out.println("abaixo do peso");
            }
            else if (IMC >= 19.1  && IMC < 25.8) {
                System.out.println("no peso normal");
            }
            else if (IMC >= 25.8  && IMC < 27.3) {
                System.out.println("marginalmente acima do peso");
            }
            else if (IMC >= 27.3  && IMC < 32.3){
                System.out.println("acima do peso ideal");
            }
            else{
                System.out.println("Obeso");
            }
        }
        else{
            System.out.println("Informe um sexo valido!");
        }

        teclado.close();

    }
}
