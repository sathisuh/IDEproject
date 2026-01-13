package basics;

public class twoArr {
    public static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
//                {7, 8, 9}
        };
        int[][] arr = new int[3][4];
        boolean flag=false;
        for (int i = 0; i < matrix.length ; i++) {
            if(flag) {
                for (int j = matrix[0].length - 1; j >= 0; j--) {
                    System.out.print(matrix[i][j] + " ");
                }
                flag=false;
            }
            else {
                for (int j = 0; j < matrix[0].length; j++) {
                    System.out.print(matrix[i][j] + " ");
                }
                flag=true;
            }
        }
        System.out.println();

    }
}