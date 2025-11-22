public class TwoDarrays{
    public static void printSpiral(int matrix[][]){
        int startRow=0;
        int startCol=0;
        int endRow=matrix.length-1;
        int endCol=matrix[0].length-1;

       
        while(startRow<= endRow && startCol<=endCol){
            //
            for(int j=startCol;j<=endCol;j++){
                System.out.print(matrix[startRow] [j]+" ");
            }
            //right
            for(int i=startRow+1; i<=endRow;i++){
                System.out.print(matrix[i][endCol]+" ");
            }

            //bottom
            for(int j=endCol-1;j>=startCol;j--){
                if(startCol==endCol){
                    break;
                }
                System.out.print(matrix[endRow][j]+" ");
            }

            //left
            for(int i=endRow-1;i>=startRow+1;i--){
                if(startCol==endCol){
                    break;
                }
                System.out.print(matrix[i][startCol]+" ");
            }

            startCol++;
            startRow++;
            endCol--;
            endRow--; 
        }
        System.out.println();     
    
    
    }

    public static int diagonalSum(int matrix[][]){
        int sum=0;
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(i==j){
                    sum += matrix[i][j];
                }
                else if(i+j== matrix.length-1){
                    sum += matrix[i][j];
                }
            }
        }
        return sum;
    }


    public static boolean staircaseSearch(int matrix[][],int key){
        int row=0,col=matrix[0].length-1;

        while(row<matrix.length && col >=0){
            if(matrix[row][col]== key){ 
                System.out.println("found key at("+ row +"," + col +")");
                return true;
            }
            else if(key<matrix[row][col]){
                col--;
            }
            else{
                row++;
            }
        }
        System.out.println("key not found!");
        return false;
    }

     public static void main(String args[]){
        int matrix[][]={{10,20,30,40},
                        {15,26,37,48},
                        {9,10,11,12},
                        {33,44,55,76}};
        //printSpiral(matrix);
        //System.out.println(diagonalSum(matrix));
        int key=33;
        staircaseSearch(matrix,key);          
    }

}