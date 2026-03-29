import java.lang.runtime.SwitchBootstraps;
import java.util.Scanner;

import javax.sound.sampled.SourceDataLine;

public class Exercico_4 {
    public static void main(String[] args) {


        Scanner leitor = new Scanner(System.in); 
        char opcao;
        int conttentativas=0;
        int tentMaximas=3;

        do {

            System.out.println("o que é um signiffier: ");
            System.out.println("A) Switch");
            System.out.println("B) for");
            System.out.println("C) While");
            System.out.println("D) do-wile");
            System.out.println("E) if");

            System.out.println("Digite a opção correta para encerra o programa: ");
            opcao = Character.toLowerCase(leitor.next().charAt(0));
            conttentativas++;

            switch (opcao) {
                case 'A', 'B', 'D', 'E':
                    System.out.println();

                    break;
                case 'c':
                    System.out.println("Resposta correta");
                    System.out.println("Voce acertou na tentativa " + conttentativas);
                default:
                
                    System.out.println("Opção Invalida: ");
                    conttentativas--;
            }

        } while (opcao != 'c' && conttentativas < tentMaximas);
        {
            if (opcao != 'c') {
                System.out.println("Você atingiu o limite de tentativas!");

            }
            leitor.close();

        }
    }
}