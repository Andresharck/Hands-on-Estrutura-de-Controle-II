package Hands_on;

//Declaração de variveis 
public class Exercico_2 {
    public static void main(String[] args) {
     
      //Raio da terra em Km 
      double raio = 6371.01;
      
       // Declarando as latitudes e longitudes 

       double lat1 = 25;
       double long1 = 35;
       double lat2 = 35.5;
       double long2 = 25.5;

       //Conversão de graus para radianos

        lat1 = Math. toRadians (lat1);
        lat2 = Math.toRadians (lat2);
        long1 = Math. toRadians (long1);
        long2 = Math.toRadians (long2);

        double distancia = raio * Math .acos(Math.sin(lat1) * Math.sin(lat2) + Math.cos(lat1) * Math.cos(lat2) * Math.cos(long1 - long2));

        System.out.println("A localização inimiga é: "+ distancia+ " KM ");






  
        


       
    }
}
