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
                System.out.println("Ingrese la puntuacion para la pelicula: " + peliculas[j]);

                puntuacion = entrada.nextInt();
                
                datos[i][j] = puntuacion;

            }

        }
        int [] total = new 
            int [peliculas.length];
            double [] prom = new
            double [peliculas.length];
            for (int j = 0; j < peliculas.length; j++){
                int suma = 0;
                for (int i = 0; i < cantidad; i++){
                    suma += datos [i][j];
                }
                total [j] = suma;
                prom[j] = (double) suma / cantidad;
            }
        int max = 0, min = 0;
        for (int j = 1; j < peliculas.length; j++){
            if (total[j] > total [max]) max = j;
            if (total[j] < total [min]) min = j;
        }
        System.out.println("** Reporte Final**");
        System.out.println("Nombre del encuestado: "+nombre);
        for (int i = 0; i < cantidad; i++){
            System.out.println("Votante # "+(i+1)+": ");
            for (int j = 0; j < peliculas.length; j++){
                System.out.println(peliculas[j] += "=" + datos [i][j] + " ");
            }
            int mejor = 0; 
            int peor = 0;
            for (int j = 1; j < peliculas.length; j++){
                if (datos [i][j] > datos [i][mejor]) mejor = j;
                if (datos [i][j] < datos [i][peor]) peor =j;
            }
            System.out.println("Mejor: "+peliculas[mejor]+" Peor: "+peliculas[peor]);
            System.out.println();
        }
        System.out.println("***** TOTAL DE PROMEDIOS ******");
        for (int j = 0; j < peliculas.length; j++){
            System.out.println(peliculas[j] + "= Total Votos: "+ total[j]+"\nPROMEDIO: "+ prom[j]);
        }
        System.out.println("Pelicula mas Votada: "+peliculas[max]);
        System.out.println("Pelicula menos Votada: "+peliculas[min]);
    
        for (int i = 0; i < peliculas.length -1; i++){
            for (int j = 0; j < peliculas.length -1 -i; j++){
                if (total[j] < total[j + 1]){
                    int n1 = total[j];
                    total[j] = total[j+1];
                    total[j +1] = n1;

                    String n2 = peliculas[j];
                    peliculas[j] = peliculas[j +1];
                    peliculas[j +1] = n2;
                }
            }
        }
        System.out.println("*** Peliculas de mayor a menor***");
        for (int j = 0; j < peliculas.length; j++){
            System.out.println(peliculas[j] + "="+total[j]);
        }
        System.out.println("**** GRAFICA DE VOTOS ****");
        for (int j = 0; j < peliculas.length; j++){
            System.out.println(peliculas[j]+": ");
            for (int k = 0; k < total[j]; k++){
                System.out.print("*");
            }
             System.out.println("total :"+ total[j]);
        }


    }
}
