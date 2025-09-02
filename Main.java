import java.util.Scanner;

class Main {
    public static void main (String []args){
        Scanner entrada = new Scanner(System.in);
        String[] peliculas = {
            "DUMBO", "EL CONJURO", "EL ARO", "SCARFACE", "CARS",
            "TOY STORY", "LA MONJA", "WANTED", "TRANSFORMERS LA UNO", "CREPUSCULO"
        };

        System.out.println("Cuantas personas van a votar?");
        int cantidad = entrada.nextInt();
        int[][] votos = new int[cantidad][peliculas.length];

        for(int i = 0; i < cantidad; i++) {
            System.out.println("PERSONA " + (i + 1));
            for(int j = 0; j < peliculas.length; j++) {
                int voto;
                do {
                    System.out.print("Ingrese su voto para " + peliculas[j] + " (1-5): ");
                    voto = entrada.nextInt();
                    if(voto < 1 || voto > 5) {
                        System.out.println("Voto invalido. Debe ser entre 1 y 5.");
                    }
                } while(voto < 1 || voto > 5);
                votos[i][j] = voto;
            }
        }

        int[] totales = new int[peliculas.length];
        for(int j = 0; j < peliculas.length; j++) {
            for(int i = 0; i < cantidad; i++) {
                totales[j] += votos[i][j];
            }
        }
        System.out.println("\nPROMEDIO DE VOTOS POR PELICULA:");
        for(int j = 0; j < peliculas.length; j++) {
            double promedio = (double)totales[j] / cantidad;
            System.out.println(peliculas[j] + ": Promedio = " + promedio);
        }

        int max = totales[0], min = totales[0], idxMax = 0, idxMin = 0;
        for(int j = 1; j < peliculas.length; j++) {
            if(totales[j] > max) { max = totales[j]; idxMax = j; }
            if(totales[j] < min) { min = totales[j]; idxMin = j; }
        }
        System.out.println("Mas votada: " + peliculas[idxMax] + " con " + max + " votos");
        System.out.println("Menos votada: " + peliculas[idxMin] + " con " + min + " votos");

        System.out.println("\nREPORTE FINAL POR PERSONA:");
        for(int i = 0; i < cantidad; i++) {
            System.out.println("Persona " + (i+1) + ":");
            int maxVoto = votos[i][0], idxMaxP = 0;
            for(int j = 0; j < peliculas.length; j++) {
                System.out.println("  " + peliculas[j] + ": " + votos[i][j]);
                if(votos[i][j] > maxVoto) { maxVoto = votos[i][j]; idxMaxP = j; }
            }
            System.out.println("  Mejor película para él/ella: " + peliculas[idxMaxP] + " con " + maxVoto + " votos\n");
        }

        String[] pelisOrdenadas = new String[peliculas.length];
        int[] votosOrdenados = new int[totales.length];
        for(int i = 0; i < peliculas.length; i++) {
            pelisOrdenadas[i] = peliculas[i];
            votosOrdenados[i] = totales[i];
        }
        for(int i = 0; i < pelisOrdenadas.length-1; i++) {
            for(int j = i+1; j < pelisOrdenadas.length; j++) {
                if(votosOrdenados[j] > votosOrdenados[i]) {
                    int tempV = votosOrdenados[i]; votosOrdenados[i] = votosOrdenados[j]; votosOrdenados[j] = tempV;
                    String tempP = pelisOrdenadas[i]; pelisOrdenadas[i] = pelisOrdenadas[j]; pelisOrdenadas[j] = tempP;
                }
            }
        }
        System.out.println("\nPelículas ordenadas de más a menos votos:");
        for(int i = 0; i < pelisOrdenadas.length; i++) {
            System.out.println(pelisOrdenadas[i] + ": " + votosOrdenados[i] + " votos");
        }

        // Gráfica de votos por película
        System.out.println("\nGráfica de votos por película:");
        for(int j = 0; j < peliculas.length; j++) {
            System.out.print(peliculas[j] + " (" + totales[j] + "): ");
            for(int k = 0; k < totales[j]; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}