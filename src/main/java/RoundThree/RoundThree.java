package RoundThree;

public class RoundThree {
    String s1 = "tests";
    String s2 = "Hallo";


    public RoundThree(){
    }

    public void setS1(String s1) {
        this.s1 = s1;
    }

    public void setS2(String s2) {
        this.s2 = s2;
    }



    // wat moet ik doen:
//    Givven 2 Strings met gelijke lengte.
//    iterate door de String en wissel inhoud met ander indices of same, tot als we s1 en 2 gelijk zijn.

    public boolean calculateString(){
        StringBuilder build1 = new StringBuilder(this.s1);

        for(int i = 0; i < build1.length(); i++){
            char firstChar = build1.charAt(i);

            for(int j = 0; j < build1.length(); j++){
                char secondChar = build1.charAt(j);
                StringBuilder swappingBuilder = new StringBuilder(build1);
                swappingBuilder.setCharAt(i,secondChar);
                swappingBuilder.setCharAt(j, firstChar);

                String swappedString = swappingBuilder.toString();
                System.out.println("checking : " + swappingBuilder);
                if(swappedString.equals(this.s2)){
                    return true;
                }
            }
        }
        return false;

    }




}
