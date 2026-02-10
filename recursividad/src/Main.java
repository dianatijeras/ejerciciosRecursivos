public class Main {
    public static void main(String[] args){
        int[] arreglo = crearArreglo();
        System.out.println("Recorrer arreglo:");
        recorrerArreglo(arreglo, 0);

        int[][] matriz = crearMatriz();
        System.out.println("Recorrer matriz:");
        recorrerMatriz(matriz, 0, 0);

        System.out.println("Recorrer diagonal principal:");
        recorrerDiagonal(matriz, 0);

    }

    /**
     * Metodo para crear y llenar un arreglo
     * @return
     */
    public static int[] crearArreglo(){
        int[] arreglo = new int[5];
        arreglo[0] = 10;
        arreglo[1] = 20;
        arreglo[2] = 30;
        arreglo[3] = 40;
        arreglo[4] = 50;

        return arreglo;
    }

    /**
     * Metodo para recorrer un arreglo de forma recursiva
     * recursividad DIRECTA (el metodo se llama a si mismo)
     * recursiva LINEAL (solo hay una llamada recursiva)
     * recursiva DE COLA (la llamada recursiva es la ultima instruccion)
     * @param arreglo
     * @param i
     */
    public static void recorrerArreglo(int[] arreglo, int i){
        // CASO BASE
        if (i == arreglo.length){
            return;
        }

        // CASO RECURSIVO
        System.out.println(arreglo[i]);
        recorrerArreglo(arreglo, i + 1);
    }


    /**
     * Metodo para crear y llenar una matriz
     * @return
     */
    public static int[][] crearMatriz(){
        int[][] matriz = new int[3][3];
        matriz[0][0] = 1;
        matriz[0][1] = 2;
        matriz[0][2] = 3;

        matriz[1][0] = 4;
        matriz[1][1] = 5;
        matriz[1][2] = 6;

        matriz[2][0] = 7;
        matriz[2][1] = 8;
        matriz[2][2] = 9;

        return matriz;
    }

    /**
     * Metodo para recorrer una matriz de forma recursiva
     * recursividad DIRECTA (el metodo se llama a si mismo)
     * recursividad LINEAl (solo hay una llamada recursiva)
     * recursividad DE COLA (la llamada recursiva es la ultima instruccion)
     * @param matriz
     * @param fila
     * @param columna
     */
    public static void recorrerMatriz(int[][] matriz, int fila, int columna){
        // CASO BASE
        if(fila == matriz.length){
            return;
        }

        // CAMBIO DE FILA
        if(columna == matriz[fila].length){
            recorrerMatriz(matriz, fila + 1, 0);
            return;
        }

        // CASO RECURSIVO
        System.out.println(matriz[fila][columna]);
        recorrerMatriz(matriz, fila, columna + 1);
    }


    /**
     * Metodo para recorrer la diagonal principal de una matriz de forma recursiva
     * recursividad DIRECTA (el metodo se llama a si mismo)
     * recursividad LINEAl (solo hay una llamada recursiva)
     * recursividad DE COLA (la llamada recursiva es la ultima instruccion)
     * @param matriz
     * @param i
     */
    public static void recorrerDiagonal(int[][] matriz, int i){

        // CASO BASE
        if(i == matriz.length){
            return;
        }

        // CASO RECURSIVO
        System.out.println(matriz[i][i]);
        recorrerDiagonal(matriz, i + 1);
    }
}