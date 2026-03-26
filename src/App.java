// Nome: Luca Barbosa Rodrigues
// Matrícula: 1252211620889

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        
        int soma = 0; 
        int numero = -1;

        while (numero != 0) { 
            System.out.print("Digite um numero (0 para encerrar):");
            numero = leitor.nextInt();
            
            
            soma = soma + numero; 
        }

        
        System.out.println("Soma total: " + soma);
        
        leitor.close();
    }
}