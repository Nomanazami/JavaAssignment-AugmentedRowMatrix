    //pivot code that elementory row convert into augmentd row and diagnol in 1     
    
    // while(true)
    // {
    //     System.out.print("Enter pivot row:");
    //     int pr = inp.nextInt();

    //     System.out.print("Enter pivot col:");
    //     int pc = inp.nextInt();

    //     double pivot = matrix[pr-1][pc-1];

    //     for(int j=0; j<cols; j++)
    //     {
    //         matrix[pr-1][j] = matrix[pr-1][j] / pivot;
    //     }

    //     System.out.println("Matrix after making pivot = 1");
    //     displayMatrix(matrix, rows, cols);

    //     System.out.print("Continue? (y/n): ");
    //     String yn = inp.next();

    //     if(yn.equals("n"))
    //         break;

    // }


import java.util.Scanner;

    class Matrix {

        static void makeZero(double[][] matrix, int rows, int cols, int pivotRow, int pivotCol)
{
    for(int i=0; i<rows; i++)
    {
        if(i != pivotRow)   // pivot row skip
        {
            double c = matrix[i][pivotCol];

            for(int j=0; j<cols; j++)
            {
                matrix[i][j] = matrix[i][j] - c * matrix[pivotRow][j];
            }
        }
    }
}

    static void displayMatrix(double[][] matrix,int rows,int cols)
    {
        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<cols;j++)
            {
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args)
    {

    Scanner inp = new Scanner(System.in);

    int rows = 3;
    int cols = 4;

    double[][] matrix =
    {
    {3,3,6,1},
    {2,3,9,4},
    {1,2,4,6}
    };

    System.out.println("Original Matrix");

    displayMatrix(matrix,rows,cols);

//while(true) ki waja sy loop bar  bar chal rha tha a 3 bar chaly ga // for(int r=0; r<rows; r++)

    int r=0;
    while(r<rows)
    {
    r++;
    System.out.print("Enter pivot row (0 to exit):");
    int pr = inp.nextInt();

    if(pr==0)
    break;

    System.out.print("Enter pivot column:");
    int pc = inp.nextInt();

    double pivot = matrix[pr-1][pc-1];


    // diagonal ko 1 banana
    for(int j=0;j<cols;j++)
    {
    matrix[pr-1][j] = matrix[pr-1][j] / pivot;
    }

    // non diagonal ko 0 banana
   
   makeZero(matrix, rows, cols, pr-1, pc-1);

    System.out.println("Matrix after pivot operation");

    displayMatrix(matrix,rows,cols);

    }

    }
    }