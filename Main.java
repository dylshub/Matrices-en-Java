import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String[] peliculas = {
            "DUMBO", "EL CONJURO", "EL ARO", "SCARFACE", "CARS",
            "TOY STORY", "LA MONJA", "WANTED", "TRANSFORMERS", "CREPUSCULO"
        };

        System.out.print("¿Cuántas personas van a votar? ");
        int personas = entrada.nextInt();

        int[][] votos = new int[personas][peliculas.length];
        int[] totalPorPelicula = new int[peliculas.length];

   
        for (int i = 0; i < personas; i++) {
            System.out.println("\nPersona #" + (i + 1));
            for (int j = 0; j < peliculas.length; j++) {
                int voto;
                do {
                    System.out.print("Puntuación para \"" + peliculas[j] + "\" (1 a 5): ");
                    voto = entrada.nextInt();
                    if (voto < 1 || voto > 5) {
                        System.out.println("Puntuación inválida. Intente de nuevo.");
                    }
                } while (voto < 1 || voto > 5);
                votos[i][j] = voto;
                totalPorPelicula[j] += voto;
            }
        }

        
        System.out.println("\nResultados:");
        int indiceMayor = 0;
        int indiceMenor = 0;

        for (int i = 0; i < peliculas.length; i++) {
            double promedio = (double) totalPorPelicula[i] / personas;
            System.out.println(peliculas[i] + " - Total puntos: " + totalPorPelicula[i] + ", Promedio: " + promedio);

        
            System.out.print("Gráfico: ");
            int estrellas = (int)(promedio + 0.5); 
            for (int j = 0; j < estrellas; j++) {
                System.out.print("*");
            }
            System.out.println("");

            if (totalPorPelicula[i] > totalPorPelicula[indiceMayor]) {
                indiceMayor = i;
            }
            if (totalPorPelicula[i] < totalPorPelicula[indiceMenor]) {
                indiceMenor = i;
            }
        }

      
        System.out.println("\nPelícula más votada: " + peliculas[indiceMayor] + " (" + totalPorPelicula[indiceMayor] + " puntos)");
        System.out.println("Película menos votada: " + peliculas[indiceMenor] + " (" + totalPorPelicula[indiceMenor] + " puntos)");
    }
}
