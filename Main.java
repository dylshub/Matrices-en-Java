import java.util.Scanner;

class Main {
    public static void main (String []args){
        Scanner entrada = new Scanner(System.in);

        String[] peliculas = new String[10];

        peliculas[0] = "BUSCANDO A NEMO";
        peliculas[1] = "ALICIA EN EL PAIS DE LAS MARAVILLAS";
        peliculas[2] = "DORI";
        peliculas[3] = "THOR";
        peliculas[4] = "AVENGERS: INFINITI WAR";
        peliculas[5] = "LUCI";
        peliculas[6] = "RAPIDOS Y FURIOSOS";
        peliculas[7] = "SIEMPRE A TU LADO";
        peliculas[8] = "EL REY LEON";
        peliculas[9] = "LOS PINGUINOS DE MADAGASCAR";


        int [][] datos;

        int carnet;

        int cantidad;

        int puntuacion = 0;

        String nombre;

        int i = 0;
        int j = 0;

        System.out.println("INGRESE SU NOMBRE: ");
        nombre = entrada.next();

        System.out.println("BIENVENIDO " + nombre + " AL SISTEMA DE CALIFICACION DE PELICULAS");

        System.out.println("Identifiquese con su carnet:");
        carnet = entrada.nextInt();

        System.out.println("Cuantas personas calificarán las peliculas? ");
        cantidad = entrada.nextInt();

        datos = new int [cantidad][10];

        for(i = 0; i< cantidad; i ++){
            System.out.println("PERSONA "+ (i + 1));
            for(j = 0; j < 10; j++){
                do{
                System.out.println("Ingrese la puntuacion para la pelicula: " + peliculas[j]);

                puntuacion = entrada.nextInt();
                
                datos[i][j] = puntuacion;
            if(puntuacion<1 || puntuacion>5){
                 System.out.println("Ingrese una puntuacion valida");
            }
            }while (puntuacion<1 || puntuacion>5);
            }
            }
        
        int [] sumapeli= new int [peliculas.length];

        for (j = 0; j < peliculas.length; j++){
            for (i = 0; i < cantidad; i++){
                sumapeli[j] += datos[i][j];
            }  
        }

        int mas_vot = sumapeli[0];
        int menos_vot = sumapeli[0];

        String mas_votadas = peliculas[0];
        String menos_votadas = peliculas[0];

        for (j = 1; j < peliculas.length; j++){
            if(sumapeli[j] > mas_vot){
                mas_vot = sumapeli[j];
                mas_votadas = peliculas[j];
            }
            if (sumapeli[j] < menos_vot){
                menos_vot = sumapeli[j];
                menos_votadas = peliculas[j];
            }
        }
        System.out.println("**********RESULTADOS**********");
        for(j = 0 ; j < peliculas.length; j++){
            System.out.println(peliculas[j] + " -- " + sumapeli[j] + " votos ");
        }

        System.out.println("La pelicula mas votada es: " + mas_votadas + " con " + mas_vot + " votos ");
        System.out.println("La pelicula menos votada es: " + menos_votadas + " con " + menos_vot + " votos ");
}
}
