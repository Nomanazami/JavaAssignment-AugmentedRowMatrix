import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner inp = new Scanner(System.in);
    int rows = 3;
    int cols =  4;

    int [][] matrix = {{-4,2,5,10},{2,-3,4,1},{3,5,9,0}};

    System.out.println("Your Org Matrix is :");

    for(int i=0; i<rows; i++){
        for(int j=0; j<cols; j++){
            System.out.print(matrix[i][j] + " ");
        }
    System.out.println();
    }
    // ``````````````````````
    
    int r=0;
    while(r<rows)
    {
    r++;
    System.out.print("Enter pivot row:");
    int pr = inp.nextInt();

    if(pr==0)
    break;

    System.out.print("Enter col:");
    int pc = inp.nextInt();
    // System.out.print("Enter const:");
    // int c = inp.nextInt();


    int pivot = matrix[pr-1][pc-1];


    // diagonal ko 1 banana
    // for(int j=0;j<cols;j++)
    // {
    // matrix[pr-1][j] = matrix[pr-1][j] / pivot;
    // }
    for(int j=0; j<cols; j++){
        // matrix[pr-1][j] = c / matrix[r-1][j];
        matrix[pr-1][j] = matrix[pr-1][j] / pivot;
    }

    //  System.out.println("final matrix is :");
    for(int i=0; i<rows; i++){
        for(int j=0; j<cols; j++){
            System.out.print(matrix[i][j] + " ");
        }
    System.out.println();
    }
        
// `````````````````````````````````````

    
}

}
    }
