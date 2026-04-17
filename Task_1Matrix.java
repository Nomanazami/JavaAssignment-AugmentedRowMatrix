import java.util.Scanner;
    class Matrix{

        static void subMatrix(int[][] matrix, int cols, int i, int j, int k){

    for (int col=0; col<cols; col++){
        matrix[i-1][col] = matrix[i-1][col] - k * matrix[j-1][col];
    }
}

       static void multiplyMatrix(int[][] matrix, int cols, int r, int c){

    for(int j=0; j<cols; j++){
        matrix[r-1][j] = c * matrix[r-1][j];
    }
}

        static void displayMatrix(int[][] matrix,int rows,int cols){

    for(int i=0; i<rows; i++){
        for(int j=0; j<cols; j++){
            System.out.print(matrix[i][j] + " ");
        }
        System.out.println();
    }
}


        public static void main(String[] args){
        Scanner inp = new Scanner(System.in);

        int rows = 3;
        int cols = 4;

        int [][] matrix = {{3,3,6,1},{2,3,9,4},{1,2,4,6}};
        
        System.out.println("Original Matrix");

        displayMatrix(matrix, rows, cols);

    // Apply Operation 1 : Ri = c * Ri

        System.out.print("Enter row:");
        int r = inp.nextInt();

        System.out.print("Enter constant:");
        int c = inp.nextInt();

        multiplyMatrix(matrix, cols, r, c);

       displayMatrix(matrix, rows, cols);

    // Apply Operation 2 : Ri = Ri - k * Rj

        System.out.print("Enter row i:");
        int i = inp.nextInt();

        System.out.print("Enter row j:");
        int j = inp.nextInt();

        System.out.print("Enter const c:");
        int k = inp.nextInt();

        subMatrix(matrix, cols, i, j, k);

        displayMatrix(matrix, rows, cols);
        }}


















































































































