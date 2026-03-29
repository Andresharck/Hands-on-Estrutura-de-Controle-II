import java.util.Scanner;

//DECLARANDO VARIAVEIS
public class Exercico_3 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        //COMEÇANDO O CODIGO 
        System.out.println("Digite uma palavra: ");

        String texto = leitor.nextLine();
    
        //CONTADORES 
        int letras = 0;
        int espaco = 0; 
        int numeros = 0; 
        int outros = 0;

        //verificação
        for(int i = 0; i < texto.length(); i ++) {
            char c = texto.charAt(i);
            
          if  (Character.isLetter(c)){ letras ++;

          }else if (Character.isDigit(c)){ numeros ++;

          } else if (Character.isWhitespace(c)){ espaco ++;

          } else{ outros ++;}
        


         
         }
           
         System.out.println("letras: " + letras ); 
            System.out.println("Números: " + numeros);
            System.out.println("Espaços: " + espaco);
            System.out.println("Outros: " + outros);
            leitor.close();


         }
           

         }

            
