package RoundOne;
import java.util.HashSet;

public class RoundOne {



//// problem 1
    public String createHashSet(String[][] listOfList) {
        HashSet<String> cityDepartures = new HashSet<String>();
        String result = "";

        for (int i = 0; i <= (listOfList.length - 1); i++) {
            // Voeg de stad toe aan de set
            cityDepartures.add(listOfList[i][0]);
        }

        for(int i = 0; i <= (listOfList.length - 1); i++){
            if (!cityDepartures.contains(listOfList[i][1])){
                result = listOfList[i][1];
                break;
            }
        }

        return result;
    }

}
