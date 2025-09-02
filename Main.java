import java.util.Scanner;

class Main {
    public static void main (String []args){
        Scanner entrada = new Scanner(System.in);

        String[] peli = new String[10];

        peli[0] = "DUMBO";
        peli[1] = "EL CONJURO";
        peli[2] = "EL ARO";
        peli[3] = "SCARFACE";
        peli[4] = "CARS";
        peli[5] = "TOY STORY";
        peli[6] = "LA MONJA";
        peli[7] = "WANTED";
        peli[8] = "TRANSFORMERS LA UNO";
        peli[9] = "CREPUSCULO";


        int [][] votos;

        int carnet;

        int numper;

        int voto;

        String nombre;

        System.out.println("INGRESE SU NOMBRE: ");
        nombre = entrada.next();
        System.out.println("BIENVENIDO A EL FESTIVAL DEL CINE " + nombre);

        System.out.println("BIENVENIDO " + nombre + " AL SISTEMA DE CALIFICACION DE PELICULAS");

        System.out.println("Identifiquese con su carnet:");
        carnet = entrada.nextInt();

        System.out.println("Cuantas personas calificarán las peliculas? ");
        numper = entrada.nextInt();

        votos = new int [numper][10];

        for(int i = 0; i< numper; i ++){
            System.out.println("PERSONA # "+ (i + 1));
            for(int j = 0; j < 10; j++){
                do{
                    System.out.println("Ingrese la puntuacion para la pelicula: " + peli[j]);
                    voto = entrada.nextInt();
                }while(voto < 1 || voto > 5);
                votos[i][j] = voto;

            }
        }
        int [] total = new
        int [peli.length];
        double [] prom = new
        double [peli.length];  
        for (int j = 0; j < peli.length; j++){
            int suma = 0;
            for(int i = 0; i < numper; i++){
                suma += votos[i][j];
            }
                total[j] = suma;
                prom[j] = (double) suma / numper;
            }
        int max = 0, min = 0;
        for (int j = 1; j < peli.length; j++){
            if (total[j] > total [max]) max = j;
            if (total[j] < total [min]) min = j;
        }
        System.out.println("-----REPORTE FINAL-----");
        System.out.println("ENCUESTADOR: " + nombre);
        for (int i = 0; i < numper; i++){
            System.out.println("VOTANTE #" + (i+1) + ": ");
            for (int j = 0; j < peli.length; j++ ){
                System.out.println(peli[j] += " = " + votos [i][j] + " ");
            }
            int mejor = 0, peor = 0;
            for (int j = 1; j < peli.length; j++){
                if (votos [i][j] > votos [i][mejor]) mejor = j;
                if (votos [i][j] < votos [i][peor]) peor = j;
            }
            System.out.println(" ! Mejor: " + peli[mejor] + " ! Peor: " + peli[peor]);
            System.out.println();
        }

        System.out.println("-----TOTAL PROMEDIOS-----");
        for(int j = 0; j < peli.length; j++){
            System.out.println(peli[j] + " = TOTAL VOTOS: " + total[j] + "\n PROMEDIO: " + prom[j]);
        }
        System.out.println("PELICULA MÁS VOTADA: " + peli[max]);
        System.out.println("PELICULA MENOS VOTADA: " + peli[min]);

        for (int i = 0; i < peli.length -1; i++){
            for (int j = 0; j < peli.length -1 -i; j++){
                if(total[j] < total[j + 1]){
                    int n1 = total[j];
                    total[j] = total[j + 1];
                    total[j + 1] = n1;

                    String n2 = peli[j];
                    peli[j] = peli[j + 1];
                    peli[j + 1] = n2;
                }
            }
        }
        System.out.println("PELICULAS DE MAYOR A MENOR ");
        for(int j = 0; j < peli.length; j++){
            System.out.println(peli[j] + " = " + total[j]);
        }
        System.out.println("-----GRAFICA DE VOTOS-----");
        for(int j = 0; j < peli.length; j++){
            System.out.println(peli[j] + ": ");
            for (int k = 0; k < total[j]; k++){
                System.out.print("*");
            }
            System.out.println(" ("+ total [j] +") ");
        }
    }
}
