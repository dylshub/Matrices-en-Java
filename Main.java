import java.util.Scanner;

class Main {
    public static void main (String []args){
        Scanner entrada = new Scanner(System.in);

        String[] peliculas = {
            "DUMBO", "EL CONJURO", "EL ARO", "SCARFACE", "CARS",
            "TOY STORY", "LA MONJA", "WANTED", "TRANSFORMERS LA UNO", "CREPUSCULO"
        };

        int[][] datos;
        int carnet, cantidad, puntuacion;
        String nombre;

        System.out.println("INGRESE SU NOMBRE: ");
        nombre = entrada.next();

        System.out.println("BIENVENIDO " + nombre);
        System.out.println("AL SISTEMA DE CALIFICACION DE PELICULAS");
        System.out.println("Identifiquese con su carnet:");
        carnet = entrada.nextInt();

        System.out.println("Cuantas personas calificarán las peliculas? ");
        cantidad = entrada.nextInt();

        datos = new int[cantidad][10];

        for(int i = 0; i < cantidad; i++){
            System.out.println("PERSONA #" + (i + 1));
            for(int j = 0; j < 10; j++){
                do {
                 System.out.println("Ingrese la puntuacion para la pelicula (1 a 5): " + peliculas[j]);
                puntuacion = entrada.nextInt();
                if (puntuacion < 1 || puntuacion > 5) {
                    System.out.println("Puntuación inválida. Debe estar entre 1 y 5.");
                }
            } while (puntuacion < 1 || puntuacion > 5);
                datos[i][j] = puntuacion;

            }
        }

        double[] promedios = new double[10];
        for(int j = 0; j < 10; j++){
            int suma = 0;
            for(int i = 0; i < cantidad; i++){
                suma += datos[i][j];
            }
            promedios[j] = (double)suma / cantidad;
        }

        double mayor = promedios[0];
        double menor = promedios[0];
        int indiceMayor = 0;
        int indiceMenor = 0;

        for(int j = 1; j < 10; j++){
            if(promedios[j] > mayor){
                mayor = promedios[j];
                indiceMayor = j;
            }
            if(promedios[j] < menor){
                menor = promedios[j];
                indiceMenor = j;
            }
        }

        System.out.println("\nPromedios de las películas:");
        for(int j = 0; j < 10; j++){
            System.out.println(peliculas[j] + " " + promedios[j]);
        }

        System.out.println("\nGráfica de puntuaciones promedio:");
        for(int j = 0; j < 10; j++){
            System.out.print(peliculas[j] + ": ");
            for(int k = 0; k < (int)promedios[j]; k++){
                System.out.print("*");
            }
        System.out.println();
    }

        System.out.println("\n Película con mayor puntuación promedio: " + peliculas[indiceMayor] + " (" + mayor + ")");
        System.out.println(" Película con menor puntuación promedio: " + peliculas[indiceMenor] + " (" + menor + ")");
    }
}