import java.util.HashSet;

public class Main {

    static void main(String[] args) {
        // Hier definiëren we de data
        // TEST CASE 1: De Standaard (Langer pad)
        String[][] paths1 = {{"B", "C"}, {"D", "E"}, {"C", "D"}, {"A", "B"}};
        System.out.println("Test 1 (Verwacht: E) -> Resultaat: " + createHashSet(paths1));

        // TEST CASE 2: Minimale input
        String[][] paths2 = {{"Antwerpen", "Gent"}};
        System.out.println("Test 2 (Verwacht: Gent) -> Resultaat: " + createHashSet(paths2));

        // TEST CASE 3: Out of Order
        String[][] paths3 = {{"New York", "Lima"}, {"London", "New York"}, {"Lima", "Sao Paulo"}};
        System.out.println("Test 3 (Verwacht: Sao Paulo) -> Resultaat: " + createHashSet(paths3));

        // TEST CASE 4: Namen met spaties
        String[][] paths4 = {{"San Francisco", "Mount Everest"}, {"Mount Everest", "Den Haag"}};
        System.out.println("Test 4 (Verwacht: Den Haag) -> Resultaat: " + createHashSet(paths4));
    }

    public static String createHashSet(String[][] listOfList) {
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