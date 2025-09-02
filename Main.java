import java.util.Scanner;

class Main {
    public static void main (String []args){
        Scanner entrada = new Scanner(System.in);

        String[] peliculas = new String[10];

        peliculas[0] = "BUSCANDO A NEMO";
        peliculas[1] = "VIVO";
        peliculas[2] = "ESTACION ZOMBI";
        peliculas[3] = "KPOP DEMON HUTERS";
        peliculas[4] = "SPIDERMAN";
        peliculas[5] = "ALICIA EN EL PAIS DE LAS MARAVILLAS";
        peliculas[6] = "LUCA";
        peliculas[7] = "MALEFICA";
        peliculas[8] = "IROMAN";
        peliculas[9] = "SHREK";


        int [][] datos;

        int carnet = 0;

        int cantidad = 0;

        int puntuacion = 0;

        int i = 0;
        int j = 0;

        String nombre;

        System.out.println("INGRESE SU NOMBRE: ");
        nombre = entrada.next();

        System.out.println("BIENVENIDO " + nombre + " AL SISTEMA DE CALIFICACION DE PELICULAS");

        System.out.println("Identifiquese con su carnet:");
        carnet = entrada.nextInt();

        System.out.println("Cuantas personas calificarán las peliculas? ");
        cantidad = entrada.nextInt();

        datos = new int [cantidad][peliculas.length];

        for(i = 0; i< cantidad; i ++){
            System.out.println("PERSONA "+ (i + 1));
            for(j = 0; j < peliculas.length; j++){
                do{
                System.out.println("Ingrese la puntuacion para la pelicula: " + peliculas[j]);
                puntuacion = entrada.nextInt();
                }while(puntuacion <= 0 || puntuacion > 5);
                
                datos[i][j] = puntuacion;

            }

        }

        int[]suma_pel = new int[peliculas.length];

        for(j = 0; j < peliculas.length; j++){
            for(i = 0; i < cantidad; i++){
                suma_pel[j] += datos[i][j];
            }
        }

        int mas_votos = suma_pel[0];
        int menos_votos = suma_pel[0];

        String mas_votada = peliculas[0];
        String menos_votada = peliculas[0];

        for(j = 1; j < peliculas.length; j++){
            if(suma_pel[j] > mas_votos){
                mas_votos = suma_pel[j];
                mas_votada = peliculas[j];
            }
             if(suma_pel[j] < menos_votos){
                menos_votos = suma_pel[j];
                menos_votada = peliculas[j];
            }
        }

        System.out.println("\n ------ Resultados -----");
        for(j = 0; j < peliculas.length; j++){
            System.out.println(peliculas[j] + " - " + suma_pel[j] + "votos");
        }
        System.out.println("La pelicula mas votada es " + mas_votada + " con " + mas_votos + " votos ");
        System.out.println("La pelicula menos votada es " + menos_votada + " con " + menos_votos + " votos ");


    }
}
