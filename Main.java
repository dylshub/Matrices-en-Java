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


        int cantidad;

        int puntuacion;

        String nombre;

        System.out.println("INGRESE SU NOMBRE: ");
        nombre = entrada.next();

        System.out.println("BIENVENIDO " + nombre + " AL SISTEMA DE CALIFICACION DE PELICULAS");

        System.out.println("Identifiquese con su carnet:");
        int carnet = entrada.nextInt();

        System.out.println("Cuantas personas calificarán las peliculas? ");
        cantidad = entrada.nextInt();

        datos = new int [cantidad][10];

        for(int i = 0; i< cantidad; i ++){
            System.out.println("PERSONA "+ (i + 1));
            for(int j = 0; j < 10; j++){
                do {
                    System.out.println("Ingrese la puntuacion para la pelicula: " + peliculas[j] + " (1-5)");
                    puntuacion = entrada.nextInt();
                    if(puntuacion < 1 || puntuacion > 5){
                        System.out.println("Voto inválido. Debe ser entre 1 y 5. Intente de nuevo.");
                    }
                } while(puntuacion < 1 || puntuacion > 5);
                datos[i][j] = puntuacion;

            }

        }

        double[] promedios = calcularPromedios(datos);
        mostrarReporte(datos, peliculas, promedios);
        mostrarGrafico(datos, peliculas);
    }

   
    public static double[] calcularPromedios(int[][] datos){
        double[] promedios = new double[datos[0].length];
        for(int j = 0; j < datos[0].length; j++){
            int suma = 0;
            for(int i = 0; i < datos.length; i++){
                suma += datos[i][j];
            }
            promedios[j] = (double) suma / datos.length;
        }
        return promedios;
    }

    
    public static void mostrarReporte(int[][] datos, String[] peliculas, double[] promedios){
        System.out.println("\n---Reporte de votos por persona---");
        for(int i = 0; i < datos.length; i++){
            System.out.print("Persona " + (i + 1) + ": ");
            for(int j = 0; j < peliculas.length; j++){
                System.out.println(peliculas[j] + " = " + datos[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("\n---Promedio de cada película---");
        for(int j = 0; j < peliculas.length; j++){
            System.out.println(peliculas[j] + " Promedio: " + promedios[j]);
        }

        int mejor = masVotada(promedios);
        int peor = menosVotada(promedios);

        System.out.println("Película más votada: " + peliculas[mejor]);
        System.out.println("Película menos votada: " + peliculas[peor]);
    }

   
    public static int masVotada(double[] promedios){
        int pos = 0;
        for(int i = 1; i < promedios.length; i++){
            if(promedios[i] > promedios[pos]){
                pos = i;
            }
        }
        return pos;
    }

    
    public static int menosVotada(double[] promedios){
        int pos = 0;
        for(int i = 1; i < promedios.length; i++){
            if(promedios[i] < promedios[pos]){
                pos = i;
            }
        }
        return pos;
    }

 
    public static void mostrarGrafico(int[][] datos, String[] peliculas){
        int[] totales = new int[peliculas.length];
        for(int j = 0; j < peliculas.length; j++){
            for(int i = 0; i < datos.length; i++){
                totales[j] += datos[i][j];
            }
        }
        System.out.println("\n---Gráfico de votos---");
        for(int j = 0; j < peliculas.length; j++){
            System.out.print(peliculas[j] + ": ");
            for(int k = 0; k < totales[j]; k++){
                System.out.print("*");
            }
            System.out.println(" (" + totales[j] + ")");
        }
    }
}

