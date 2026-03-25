// RA: 1261947790
// Aluno: Filipe Emanuel Nobre Santos Nogueira
//Data: 25/03/2026

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
       Scanner scan = new Scanner(System.in);
       System.out.println("Digite uma nota:");
       int nota = scan.nextInt();
        while (nota > 0 || nota < 100) {
            if(!(nota > 0) || !(nota < 100)){
               System.out.println("Nota inválida digite uma nota entre 0 e 100"); 
               break;     
            } else {
                if (nota >= 90) {
                    System.out.println("Conceito: A");
                    break;
                } else if (nota >= 75 && nota < 90) {
                    System.out.println("Conceito: B");
                    break;
                } else if (nota >= 60 && nota < 75) {
                    System.out.println("Conceito: C");
                    break;
                } else {
                    System.out.println("Conceito: D (Reprovado)");
                    break;
                } 
            }
        }
        
    }
}
