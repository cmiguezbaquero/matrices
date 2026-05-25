public class Main {

    public static void main(String[] args) {

        System.out.println("Practicar mucho = aprobar :)");
    }
        // =====================================================
        // ====================== MATRICES ======================
        // =====================================================


        // 1. SUMA MATRIZ
        public static int getMatrixSum(int[][] matrix) {

            int suma = 0;

            for (int i = 0; i < matrix.length; i++) {

                for (int j = 0; j < matrix[i].length; j++) {

                    suma = suma + matrix[i][j];
                }
            }

            return suma;
        }


        // 2. MÁXIMO MATRIZ
        public static int getMatrixMax(int[][] matrix) {

            int max = matrix[0][0];

            for (int i = 0; i < matrix.length; i++) {

                for (int j = 0; j < matrix[i].length; j++) {

                    if (matrix[i][j] > max) {
                        max = matrix[i][j];
                    }
                }
            }

            return max;
        }


        // 3. CONTAR PARES MATRIZ → ARRAY
        public static int[] getEvenMatrix(int[][] matrix) {

            int count = 0;

            for (int i = 0; i < matrix.length; i++) {

                for (int j = 0; j < matrix[i].length; j++) {

                    if (matrix[i][j] % 2 == 0) {
                        count++;
                    }
                }
            }

            int[] result = new int[count];

            int k = 0;

            for (int i = 0; i < matrix.length; i++) {

                for (int j = 0; j < matrix[i].length; j++) {

                    if (matrix[i][j] % 2 == 0) {

                        result[k] = matrix[i][j];
                        k++;
                    }
                }
            }

            return result;
        }


        // 4. MATRIZ SOLO PRIMOS (VALIDACIÓN TOTAL)
        public static boolean isPrimeMatrix(int[][] matrix) {

            for (int i = 0; i < matrix.length; i++) {

                for (int j = 0; j < matrix[i].length; j++) {

                    int num = matrix[i][j];

                    if (num <= 1) {
                        return false;
                    }

                    for (int k = 2; k < num; k++) {

                        if (num % k == 0) {
                            return false;
                        }
                    }
                }
            }

            return true;
        }


        // 5. DIAGONAL PRINCIPAL
        public static int[] getMainDiagonal(int[][] matrix) {

            int[] result = new int[matrix.length];

            for (int i = 0; i < matrix.length; i++) {

                result[i] = matrix[i][i];
            }

            return result;
        }


        // 6. DIAGONAL SECUNDARIA
        public static int[] getSecondaryDiagonal(int[][] matrix) {

            int[] result = new int[matrix.length];

            for (int i = 0; i < matrix.length; i++) {

                result[i] = matrix[i][matrix.length - 1 - i];
            }

            return result;
        }


        // 7. MÁXIMO POR FILA
        public static int[] getMaxRow(int[][] matrix) {

            int[] result = new int[matrix.length];

            for (int i = 0; i < matrix.length; i++) {

                int max = matrix[i][0];

                for (int j = 0; j < matrix[i].length; j++) {

                    if (matrix[i][j] > max) {
                        max = matrix[i][j];
                    }
                }

                result[i] = max;
            }

            return result;
        }


        // 8. CONTAR MAYORES QUE X EN MATRIZ
        public static int countGreaterMatrix(int[][] matrix, int num) {

            int contador = 0;

            for (int i = 0; i < matrix.length; i++) {

                for (int j = 0; j < matrix[i].length; j++) {

                    if (matrix[i][j] > num) {
                        contador++;
                    }
                }
            }

            return contador;
        }
    }

