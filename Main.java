//REPOSITORIO CLONADO :D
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
        String nombre;
        System.out.println("INGRESE SU NOMBRE: ");
        nombre = entrada.next();
        System.out.println("BIENVENIDO " + nombre + " AL SISTEMA DE CALIFICACION DE PELICULAS");
        System.out.println("Identifiquese con su carnet:");
        carnet = entrada.nextInt();
        System.out.println("Cuantas personas calificarán las peliculas? ");
        cantidad = entrada.nextInt();
        datos = new int [cantidad][10];
        for(int i = 0; i< cantidad; i ++){
            System.out.println("PERSONA "+ (i + 1));
            for(int j = 0; j < 10; j++){
                do{
                System.out.println("Ingrese la puntuacion para la pelicula: " + peliculas[j]);
                puntuacion = entrada.nextInt();
                }while(puntuacion < 1 || puntuacion > 5);
                datos[i][j] = puntuacion;
            }
        }
        int [] total = new int [10];
        double [] prom = new double [10];  
        for (int j = 0; j < 10; j++){
            int suma = 0;
            for(int i = 0; i < cantidad; i++){
                suma += datos[i][j];
            }
                total[j] = suma;
                prom[j] = (double) suma / cantidad;
            }
        int max = 0, min = 0;
        for (int j = 1; j < 10; j++){
            if (total[j] > total [max]) max = j;
            if (total[j] < total [min]) min = j;
        }
        System.out.println("-----REPORTE FINAL-----");
        System.out.println("ENCUESTADOR: " + nombre);
        for (int i = 0; i < cantidad; i++){
            System.out.println("VOTANTE #" + (i+1) + ": ");
            for (int j = 0; j < 10; j++ ){
                System.out.println(peliculas[j] += "=" + datos [i][j] + " ");
            }
            int mejor = 0, peor = 0;
            for (int j = 1; j < 10; j++){
                if (datos [i][j] > datos [i][mejor]) mejor = j;
                if (datos [i][j] < datos [i][peor]) peor = j;
            }
            System.out.println(" ! Mejor: " + peliculas[mejor] + " ! Peor: " + peliculas[peor]);
            System.out.println();
        }
        System.out.println("-----TOTAL PROMEDIOS-----");
        for(int j = 0; j < 10; j++){
            System.out.println(peliculas[j] + "= TOTAL VOTOS: " + total[j] + "\n PROMEDIO: " + prom[j]);
        }
        System.out.println("PELICULA MÁS VOTADA: " + peliculas[max]);
        System.out.println("PELICULA MENOS VOTADA: " + peliculas[min]);
        for (int i = 0; i < 10 -1; i++){
            for (int j = 0; j < 10 -1 -i; j++){
                if(total[j] < total[j + 1]){
                    int n1 = total[j];
                    total[j] = total[j + 1];
                    total[j + 1] = n1;
                    String n2 = peliculas[j];
                    peliculas[j] = peliculas[j + 1];
                    peliculas[j + 1] = n2;
                }
            }
        }
        System.out.println("PELICULAS DEMAYOR A MENOR ");
        for(int j = 0; j < 10; j++){
            System.out.println(peliculas[j] + "= " + total[j]);
        }
        System.out.println("-----GRAFICA DE VOTOS-----");
        for(int j = 0; j < 10; j++){
            System.out.println(peliculas[j] + ": ");
            for (int k = 0; k < total[j]; k++){
                System.out.print("*");
            }
            System.out.println("("+ total [j] + ")");
        }
    }
}