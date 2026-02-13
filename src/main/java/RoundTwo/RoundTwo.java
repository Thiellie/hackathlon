package RoundTwo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

public class RoundTwo {
    private ArrayList<Integer> testLijst;



    public RoundTwo(int[][] matrix) {
        this.testLijst = setOfNumbers(matrix);
    }

    public ArrayList<Integer> getTestLijst() {

        return testLijst;
    }



    public static boolean calculateMatrix(int[][] array, ArrayList<Integer>sortedArray){
        boolean isRijCorrect = true;
        ArrayList<Integer> arrayMatrix = new ArrayList<>();
        for(int[] list : array){
            for(int getal : list){
                arrayMatrix.add(getal);
            }
            // rijen gechecked
            Collections.sort(arrayMatrix);
            if(arrayMatrix.equals(sortedArray)){
//                isLijstCorrect = true;
                arrayMatrix.clear();
            } else {
                return isRijCorrect = false;
            };

            // nu nog kolommen

        }
        for(int item : sortedArray){
            ArrayList kolommen = new ArrayList<Integer>;
            for(int[] lijst : array){
                array[item]
            }
        }
        return true;
    }


    public ArrayList<Integer> setOfNumbers(int[][] array){
        ArrayList<Integer> listOfNumbers = new ArrayList<>();
        int arrayLength = array.length;

        for(int i = 1; i <= arrayLength; i++){
            listOfNumbers.add(i);
        }
        return listOfNumbers;
    }


}

//  1234
//  2341
//  3412
//  4123
