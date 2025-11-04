import java.util.Scanner;

public class TwoDArray {
    public static void gretestAndSmallest(int arr[][]) {
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] < min) {
                    min = arr[i][j];
                }
                if (arr[i][j] > max) {
                    max = arr[i][j];
                }
            }
        }
        System.out.println("max : " + max + " min : " + min);
    }

    public static void spiralArray(int arr[][]) {
        int startRow = 0, endRow = arr.length - 1;
        int startCol = 0, endCol = arr[0].length - 1;
        while (startRow <= endRow && startCol <= endCol) {
            for (int j = startCol; j <= endCol; j++) {
                System.out.print(arr[startRow][j]+" ");
            }
            for (int i = startRow+1; i <= endRow; i++) {
                System.out.print(arr[i][endCol]+" ");
            }
            for (int j = endCol-1; j >= startCol; j--) {
                System.out.print(arr[endRow][j]+" ");
            }
            for (int i = endRow-1; i >= startRow+1; i--) {
                System.out.print(arr[i][startCol]+" ");
            }
            startCol++;
            startRow++;
            endCol--;
            endRow--;
        }
        System.out.println();
    }
     public static void daigonalSum(int arr[][]) {
        int a=0;
        int b=0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                if(i==j){
                  a+=arr[i][j];
                }
            }
        }
        for(int i=arr.length-1;i>=0;i--){
            for(int j=arr[0].length;j>=0;j--){
                if(i==j){
                  b+=arr[i][j];
                }
            }
        }
        if(arr.length%2==1) System.out.println("sum of a = "+a+" and b= "+b +" is : "+ ((a+b)-arr[arr.length/2][arr[0].length/2]));
        else System.out.println("sum of a = "+a+" and b= "+b +" is : "+ (a+b));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter row and column : ");
        int row = sc.nextInt();
        int column = sc.nextInt();
        System.out.println("Enter row and column element : ");
        int arr[][] = new int[row][column];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        // for(int i=0;i<arr.length;i++ ){
        // for(int j=0;j<arr[i].length;j++){
        // System.out.print(arr[i][j]+" ");
        // }
        // System.out.println();
        // }
        gretestAndSmallest(arr);
        spiralArray(arr);
        daigonalSum(arr);
    }
}
