package clases;

public class Algoritmos {

    public static boolean esPar(int numero){
        return numero % 2 == 0;     
    }

    public static String stringEnReversa(String texto){
        
        String reversa = "";
        for(int i = texto.length() - 1; i >= 0; i-- ){
            reversa += texto.charAt(i);
        }
        return reversa;
    }

    public static boolean esPalindromo(String texto){
        String reversa = stringEnReversa(texto).toLowerCase();
        return texto.toLowerCase().equals(reversa);
    }

    public static void secuenciaFizzBuzz(int numero){
        for(int i = 1; i<numero; i++){
            if (i % 3 == 0  && i % 5 == 0){
                System.out.println("FizzBuzz");
            } else if( i % 3 == 0){
                System.out.println("Fizz");
            } else if( i % 5 == 0){
                System.out.println("Buzz");
            } else {
                System.out.println(i);
            }
        } 
    }

    public static boolean esPrimo(int numero){
        if(numero <= 1){
            return false;
        }

        for(int i = 2; i <= Math.sqrt(numero); i++){
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean esPrimo2(int numero){
        if(numero <= 1){
            return false;
        }

        for(int i = 2; i <= numero / 2; i++){
            if (numero % i == 0) {
                return false; 
            }
        }
        return true;
    }
}