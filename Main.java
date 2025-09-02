import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String[] peliculas = {
            "TOY TRISTE",
            "THE PELEONEROS", 
            "MI POBRE CHUCHO", 
            "EL STAD DE LOS KISS", 
            "EL CHICO DEL APARTAMENTO 5 DOCE",
            "DOCUMENTAL DE MESSIRONALDO", 
            "NEMO",
            "EL PURO JOEL ", 
            "EL FONSECA", 
            "DOS MUJERES UN CAMINO"
        };

        System.out.println("------BIENVENIDO AL CENTRO DEL VOTACION----");
        System.out.print("Ingrese el número de participantes: ");
        int votantes = entrada.nextInt();

        int[][] votos = new int[votantes][peliculas.length];
        int[] sumaVotos = new int[peliculas.length];

        for (int usuario = 0; usuario < votantes; usuario++) {
            System.out.println("\nParticipante " + (usuario + 1));
            for (int indice = 0; indice < peliculas.length; indice++) {
                int calificacion;
                do {
                    System.out.print("Califica la Siguiente Peli: \"" + peliculas[indice] + "\" (1 a 5): ");
                    calificacion = entrada.nextInt();
                    if (calificacion < 1 || calificacion > 5) {
                        System.out.println("Numero Invalido");
                    }
                } while (calificacion < 1 || calificacion > 5);
                votos[usuario][indice] = calificacion;
                sumaVotos[indice] += calificacion;
            }
        }

        System.out.println("\nResultados Finales:");
        int maxIndice = 0;
        int minIndice = 0;

        for (int i = 0; i < peliculas.length; i++) {
            double promedio = (double) sumaVotos[i] / votantes;
            System.out.println(peliculas[i] + " - Suma de votos: " + sumaVotos[i] + ", Promedio: " + promedio);

            System.out.print("Estrellas: ");
            int estrellas = (int)(promedio + 0.5); 
            for (int j = 0; j < estrellas; j++) {
                System.out.print("*");
            }
            System.out.println(" (" + promedio + ")");

            if (sumaVotos[i] > sumaVotos[maxIndice]) {
                maxIndice = i;
            }
            if (sumaVotos[i] < sumaVotos[minIndice]) {
                minIndice = i;
            }
        }
        System.out.println("-----Película más votada: -----" + peliculas[maxIndice] + " con " + sumaVotos[maxIndice] + " puntos.");
        System.out.println("****Película menos votada: ****" + peliculas[minIndice] + " con " + sumaVotos[minIndice] + " puntos.");
    }
}
