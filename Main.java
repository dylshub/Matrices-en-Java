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
        //aqui agregue la validacion de los numeros para que no sea menor a 1 ni mayor a 5
        for(int i = 0; i< cantidad; i ++){
            System.out.println("PERSONA "+ (i + 1));
            for(int j = 0; j < 10; j++){
                System.out.println("Ingrese la puntuacion para la pelicula: " + peliculas[j]);

            do{
                puntuacion = entrada.nextInt();
                if(puntuacion < 1 || puntuacion >5){
                    System.out.println("numero invalido debe ser de 1 a 5: ");
                }
            }while(puntuacion < 1  || puntuacion > 5);
            datos[i][j] = puntuacion;
            }
        }
    
        int[] totales = new int [10];
        double[] promedios = new double[10];

        for (int j = 0; j< 10; j++ ){
            int suma = 0;
             for (int i = 0; i < cantidad; i++){
                suma = suma + datos[i][j];
            }
        totales[j] = suma;
            promedios[j] = (double) suma / (double) cantidad;
        }

        
        System.out.println("\n------------- TOTAL DE PUNTOS POR PELÍCULA -------------");
        for (int j = 0; j < 10; j++){
            System.out.println(peliculas[j] + ": " + totales[j]);
        }


        System.out.println("\n------------- PROMEDIO DE PUNTOS POR PELÍCULA -------------");
        for (int j = 0; j < 10; j++){
            System.out.println(peliculas[j] + ": " + promedios[j]);
        }

        
        int pelimax = 0;
        int pelimin = 0;
        for (int j = 1; j < 10; j++){
            if (totales[j] > totales[pelimax]){ pelimax = j; }
            if (totales[j] < totales[pelimin]){ pelimin = j; }
        }


        System.out.println("\n------------- MAS Y MENOS VOTADA -------------");
        System.out.println("mas votada: " + peliculas[pelimax] + " (" + totales[pelimax] + ")");
        System.out.println("menos votada: " + peliculas[pelimin] + " (" + totales[pelimin] + ")");

        
        int[] indices = new int[10];
        for (int j = 0; j < 10; j++){ indices[j] = j; }

        boolean cambio = true;
        while (cambio){
            cambio = false;
            for (int k = 0; k < 9; k++){
                if (totales[indices[k]] > totales[indices[k+1]]){
                    int au = indices[k];
                    indices[k] = indices[k+1];
                    indices[k+1] = au;
                    cambio = true;
                }
            }
        }

         System.out.println("\n------------- ORDEN MENOS A MAS PUNTOS-------------");
        for (int pos = 0; pos < 10; pos++){
            int j = indices[pos];
            System.out.println(peliculas[j] + " -- " + totales[j]);
        }

        System.out.println("\n------------- REPORTE FINAL POR PERSONA -------------");
    
        System.out.print("Persona\t");
        for (int j = 0; j < 10; j++){
            System.out.print("P" + (j+1) + "\t");
        }
        System.out.println("Mejor\tPeor");

        for (int i = 0; i < cantidad; i++){
            int mejor = 0;
            int peor = 0;
            for (int j = 1; j < 10; j++){
                if (datos[i][j] > datos[i][mejor]){ mejor = j; }
                if (datos[i][j] < datos[i][peor]){  peor  = j; }
            }
    
            System.out.print((i+1) + "\t");
            for (int j = 0; j < 10; j++){
                System.out.print(datos[i][j] + "\t");
            }
            System.out.print(peliculas[mejor] + "\t");
            System.out.println(peliculas[peor]);
        }



        System.out.println("\n------------- ASTERISCOS -------------");
        for (int j = 0; j < 10; j++){
            System.out.print(peliculas[j] + ": ");
            for (int k = 0; k < totales[j]; k++){
                System.out.print("*");
            }
            System.out.println(" (" + totales[j] + ")");
        }

        System.out.println("\nfin del programa");
    
         }
}









       
                

        

        
       