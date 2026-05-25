public class Main {

    public static void main(String[] args) {

        System.out.println("Practicar mucho = aprobar :)");

    }
    // -----------------------------------------------------
    // 15. SUMAR MATRIZ
    // -----------------------------------------------------
    // MATRICES:
    // SIEMPRE DOBLE FOR
    // -----------------------------------------------------

    public static int getMatrixSum(int[][] matrix){

        int suma = 0;

        // recorrer filas
        for(int i = 0; i < matrix.length; i++){

            // recorrer columnas
            for(int j = 0; j < matrix[i].length; j++){

                suma += matrix[i][j];
            }
        }

        return suma;
    }



    // -----------------------------------------------------
    // 16. DEVOLVER EL MAYOR DE UNA MATRIZ
    // -----------------------------------------------------

    public static int getMatrixMax(int[][] matrix){

        int max = matrix[0][0];

        for(int i = 0; i < matrix.length; i++){

            for(int j = 0; j < matrix[i].length; j++){

                if(matrix[i][j] > max){

                    max = matrix[i][j];
                }
            }
        }

        return max;
    }



    // -----------------------------------------------------
    // 17. DEVOLVER SOLO LOS PARES DE UNA MATRIZ
    // -----------------------------------------------------

    public static int[] getEvenMatrix(int[][] matrix){

        // contar pares
        int count = 0;

        for(int i = 0; i < matrix.length; i++){

            for(int j = 0; j < matrix[i].length; j++){

                if(matrix[i][j] % 2 == 0){

                    count++;
                }
            }
        }

        // crear array final
        int[] result = new int[count];

        int k = 0;

        // rellenar
        for(int i = 0; i < matrix.length; i++){

            for(int j = 0; j < matrix[i].length; j++){

                if(matrix[i][j] % 2 == 0){

                    result[k] = matrix[i][j];

                    k++;
                }
            }
        }

        return result;
    }



    // -----------------------------------------------------
    // 18. COMPROBAR SI TODA LA MATRIZ ES PRIMA
    // -----------------------------------------------------

    public static boolean isPrimeMatrix(int[][] matrix){

        // recorrer filas
        for(int i = 0; i < matrix.length; i++){

            // recorrer columnas
            for(int j = 0; j < matrix[i].length; j++){

                int num = matrix[i][j];

                // menores o iguales a 1 NO son primos
                if(num <= 1){
                    return false;
                }

                // comprobar divisores
                for(int k = 2; k < num; k++){

                    // si divide exacto => no primo
                    if(num % k == 0){
                        return false;
                    }
                }
            }
        }

        // si ninguno falló => todos son primos
        return true;
    }


    // -----------------------------------------------------
    // 19. DIAGONAL PRINCIPAL
    // -----------------------------------------------------
    // IMPORTANTE:
    // diagonal principal => [i][i]
    // -----------------------------------------------------

    public static int[] getMainDiagonal(int[][] matrix){

        int[] result = new int[matrix.length];

        for(int i = 0; i < matrix.length; i++){

            result[i] = matrix[i][i];
        }

        return result;
    }



    // -----------------------------------------------------
    // 20. DIAGONAL SECUNDARIA
    // -----------------------------------------------------
    // MUY IMPORTANTE:
    // matrix.length - 1 - i
    // -----------------------------------------------------

    public static int[] getSecondaryDiagonal(int[][] matrix){

        int[] result = new int[matrix.length];

        for(int i = 0; i < matrix.length; i++){

            result[i] = matrix[i][matrix.length - 1 - i];
        }

        return result;
    }



    // -----------------------------------------------------
    // 21. DEVOLVER EL MAYOR DE CADA FILA
    // -----------------------------------------------------

    public static int[] getMaxRow(int[][] matrix){

        // un resultado por fila
        int[] result = new int[matrix.length];

        for(int i = 0; i < matrix.length; i++){

            // empezamos con el primero de la fila
            int max = matrix[i][0];

            for(int j = 0; j < matrix[i].length; j++){

                if(matrix[i][j] > max){

                    max = matrix[i][j];
                }
            }

            // guardar máximo de la fila
            result[i] = max;
        }

        return result;
    }



    // -----------------------------------------------------
    // 22. CONTAR NÚMEROS MAYORES QUE X
    // -----------------------------------------------------

    public static int countGreaterMatrix(int[][] matrix, int num){

        int contador = 0;

        for(int i = 0; i < matrix.length; i++){

            for(int j = 0; j < matrix[i].length; j++){

                if(matrix[i][j] > num){

                    contador++;
                }
            }
        }

        return contador;
    }
    // -----------------------------------------------------
    // 1. CONTAR CUÁNTOS CEROS HAY EN UN ARRAY
    // -----------------------------------------------------
    // MUY TÍPICO:
    // - contar elementos
    // - usar contador
    // -----------------------------------------------------

    public static int countZeros(int[] array){

        int contador = 0;

        for(int num : array){

            if(num == 0){

                contador++;
            }
        }

        return contador;
    }



    // -----------------------------------------------------
    // 2. CAMBIAR LOS NEGATIVOS POR POSITIVOS
    // -----------------------------------------------------
    // SI TE PIDEN:
    // - transformar array
    // - modificar números
    // -----------------------------------------------------

    public static int[] absoluteArray(int[] array){

        int[] result = new int[array.length];

        for(int i = 0; i < array.length; i++){

            // si es negativo
            if(array[i] < 0){

                // cambiar signo
                result[i] = array[i] * -1;
            }

            else{

                result[i] = array[i];
            }
        }

        return result;
    }



    // -----------------------------------------------------
    // 3. CONTAR NÚMEROS ENTRE DOS VALORES
    // -----------------------------------------------------
    // EJEMPLO:
    // entre 5 y 10
    // -----------------------------------------------------

    public static int countBetween(int[] array, int min, int max){

        int contador = 0;

        for(int num : array){

            // dentro del rango
            if(num >= min && num <= max){

                contador++;
            }
        }

        return contador;
    }



    // -----------------------------------------------------
    // 4. MULTIPLICAR SOLO LOS PARES
    // -----------------------------------------------------

    public static int multiplyEven(int[] array){

        int producto = 1;

        for(int num : array){

            if(num % 2 == 0){

                producto *= num;
            }
        }

        return producto;
    }



    // -----------------------------------------------------
    // 5. DEVOLVER LOS NÚMEROS MAYORES QUE X
    // -----------------------------------------------------
    // TÍPICO FILTRADO
    // -----------------------------------------------------

    public static int[] getGreaterThan(int[] array, int target){

        int count = 0;

        // contar
        for(int num : array){

            if(num > target){

                count++;
            }
        }

        int[] result = new int[count];

        int j = 0;

        // rellenar
        for(int num : array){

            if(num > target){

                result[j] = num;

                j++;
            }
        }

        return result;
    }



    // -----------------------------------------------------
    // 6. COMPROBAR SI EXISTE UN NÚMERO
    // -----------------------------------------------------

    public static boolean containsNumber(int[] array, int target){

        for(int num : array){

            if(num == target){

                return true;
            }
        }

        return false;
    }



    // -----------------------------------------------------
    // 7. DEVOLVER ÍNDICE DE UN NÚMERO
    // -----------------------------------------------------
    // SI NO EXISTE:
    // devolver -1
    // -----------------------------------------------------

    public static int indexOf(int[] array, int target){

        for(int i = 0; i < array.length; i++){

            if(array[i] == target){

                return i;
            }
        }

        return -1;
    }



    // -----------------------------------------------------
    // 8. DUPLICAR TODOS LOS ELEMENTOS
    // -----------------------------------------------------
    // EJEMPLO:
    // {1,2}
    //
    // RESULTADO:
    // {1,1,2,2}
    // -----------------------------------------------------

    public static int[] duplicateArray(int[] array){

        int[] result = new int[array.length * 2];

        int k = 0;

        for(int num : array){

            result[k] = num;
            k++;

            result[k] = num;
            k++;
        }

        return result;
    }

}
