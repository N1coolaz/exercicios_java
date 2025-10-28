import java.util.Scanner;

public class maioremenor {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Informe a quantidade de números do grupo: ");
        int qntdNum = teclado.nextInt();

        int numeros[] = new int[qntdNum];

        for (int i = 0; i < qntdNum; i++) {
            System.out.println("Informe o " + (i + 1) + "º número:");
            numeros[i] = teclado.nextInt();
        }
        int maior = numeros[0];
        int menor = numeros[0];

        for (int x = 0; x < numeros.length; x++){
            if (numeros[x] > maior){
                maior = numeros[x];
            }
            if (numeros[x] < menor) {
                menor = numeros[x];
            }
        }

        int positivos = 0;
        int negativos = 0;

        for(int z = 0; z < numeros.length; z++){
            if (numeros[z] > 0){
                positivos++;
            }
            if (numeros[z] < 0) {
                negativos++;
            }
        }

        System.out.println("Maior número: " + maior);
        System.out.println("Menor número: " + menor);

        System.out.println("Números positivos: " + positivos);
        System.out.println("Números negativos: " + negativos);
        
        teclado.close();

    }


}