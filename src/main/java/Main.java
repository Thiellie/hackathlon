import java.util.ArrayList;
import java.util.HashSet;
import RoundTwo.RoundTwo;

public class Main {

    static void main(String[] args) {
        int[][] matrix = {{1,2,3},{3,1,2},{2,3,1}};


        // TEST 1: Geldig (Zou true moeten geven)

//        int[][] matrix1 = {{1,2,3}, {3,1,2}, {2,3,1}};
//        RoundTwo roundTwo = new RoundTwo(matrix1);
//        ArrayList<Integer> testLijst = roundTwo.getTestLijst();
//        System.out.println("test1 : " + roundTwo.calculateMatrix(matrix1, testLijst));

        // TEST 2: Ongeldig - Dubbele getallen (Zou false moeten geven)
        int[][] matrix2 = {{1,2,3}, {1,2,3}, {1,2,3}};
        RoundTwo roundTwo = new RoundTwo(matrix2);
        ArrayList<Integer> testLijst = roundTwo.getTestLijst();
        System.out.println("test2 : " + roundTwo.calculateMatrix(matrix2, testLijst));
//
//        // TEST 3: Ongeldig - Getal buiten range (Zou false moeten geven)
//        int[][] matrix3 = {{1,4}, {4,1}}; // n=2, maar bevat een 4
//        RoundTwo roundTwo = new RoundTwo(matrix3);
//        ArrayList<Integer> testLijst = roundTwo.getTestLijst();
//        System.out.println("test1 : " + roundTwo.calculateMatrix(matrix3, testLijst));
    }
//    int[][] matrix = int[][] matrix = {{1,2,3},{3,1,2},{2,3,1}};
//
//
//    public static boolean checkCol(int[][] array){
//        int rowIndex = 1;
//        int maxTotal = 0;
//        int sumTotalA = 0;
//        boolean isMatrixTrue = false;
//        for(int[] list : array){
//            for(int i = 0; i > list.length; i++){
//
//            }
//            rowIndex ++;
//            isMatrixTrue = maxTotal == sumTotalA;
//        }
//        return isMatrixTrue;
//    }
//
//    public static boolean checkRow(int[][] array){
//        int input = array[0].length;
//        int maxTotal = 0;
//        int sumTotalB = 0;
//        boolean isMatrixTrue = false;
//        for(int j = 0; j > input; j++){
//            maxTotal += j;
//            sumTotalB += array[j][input - (input - j)];
//            isMatrixTrue= sumTotalB == maxTotal;
//        }
//        return isMatrixTrue;
//    };
//
//
//// problem 1
//    public static String createHashSet(String[][] listOfList) {
//        HashSet<String> cityDepartures = new HashSet<String>();
//        String result = "";
//
//        for (int i = 0; i <= (listOfList.length - 1); i++) {
//            // Voeg de stad toe aan de set
//            cityDepartures.add(listOfList[i][0]);
//        }
//
//        for(int i = 0; i <= (listOfList.length - 1); i++){
//            if (!cityDepartures.contains(listOfList[i][1])){
//                result = listOfList[i][1];
//                break;
//            }
//        }
//
//        return result;
//    }

}