import java.util.Scanner;

class Main {
    public static void main (String []args){
        Scanner entrada = new Scanner(System.in);

        String[] peliculas = new String[10];

        peliculas[0] = "DUMBO";
        peliculas[1] = "EL CONJURO";
        peliculas[2] = "EL ARO";
        peliculas[3] = "SCARFACE";
        peliculas[4] = "CARS";
        peliculas[5] = "TOY STORY";
        peliculas[6] = "LA MONJA";
        peliculas[7] = "WANTED";
        peliculas[8] = "TRANSFORMERS LA UNO";
        peliculas[9] = "CREPUSCULO";


        int [][] datos;

        int carnet;

        int cantidad;

        int puntuacion;

        int estrellas;

        String nombre;

        System.out.println("Bienvenido al sistema");
        System.out.println("-----------------------");
        do{
            System.out.println("INGRESE SU NOMBRE: ");
            nombre = entrada.next();
        }while(nombre == "");

            System.out.println("BIENVENIDO " + nombre + " AL SISTEMA DE CALIFICACION DE PELICULAS");

            System.out.println("Identifiquese con su carnet:");
            carnet = entrada.nextInt();

            System.out.println("Cuantas personas calificarán las peliculas? ");
            cantidad = entrada.nextInt();

            datos = new int [cantidad][10];

        for(int i = 0; i< cantidad; i ++){
            System.out.println("PERSONA "+ (i + 1));
                System.out.println("porfavor ingrese la puntuacion y las estrellas(1-5).");
            for(int j = 0; j < 10; j++){
                System.out.println("Ingrese la puntuacion para la pelicula: " + peliculas[j]);
                puntuacion = entrada.nextInt();

                System.out.println("Ingrese las estrellas para la pelicula: " + peliculas[j]);
                estrellas = entrada.nextInt();
                
                datos[i][j] = puntuacion;
                datos[i][j] = estrellas;
                
                System.out.println("promedio para " + peliculas[j] + " es de " + puntuacion / 50);
            }

        }
    }
}
