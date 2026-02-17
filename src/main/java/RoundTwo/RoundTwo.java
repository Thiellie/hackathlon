package RoundTwo;

import java.util.ArrayList;
import java.util.Collections;

public class RoundTwo {
    private ArrayList<Integer> testLijst;



    public RoundTwo(int[][] matrix) {
        this.testLijst = setOfNumbers(matrix);
    }

    public ArrayList<Integer> getTestLijst() {

        return testLijst;
    }



    public boolean calculateMatrix(int[][] array){
        boolean isRijCorrect = true;
        ArrayList<Integer> arrayMatrix = new ArrayList<>();
        for(int[] list : array){
            for(int getal : list){
                arrayMatrix.add(getal);
            }
            // rijen gechecked
            Collections.sort(arrayMatrix);
            if(arrayMatrix.equals(this.testLijst)){
//                isLijstCorrect = true;
                arrayMatrix.clear();
            } else {
                return isRijCorrect = false;
            };
        }
        //ik moet alle arrays van array overlopen, en daar moet ik element X van halen.
        // Dus de for int[] item moet nog in een andere loop staan zodat ik die voor elke n overloop.
        //Hier lopen we over elk nde element van een array.
        int n = array.length;
        for(int k = 0; k < n; k++){
            //voor elke n element moeten we nu de kolommen samenvoegen en controleren.
            int currentKolElem = n-(n-k);
            ArrayList<Integer> kolomList = new ArrayList<>();
            for(int[] item : array){
                kolomList.add(item[currentKolElem]);
            }
            Collections.sort(kolomList);
            if(kolomList.equals(this.testLijst)){
                kolomList.clear();
            } else {
                return false;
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