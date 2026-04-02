import java.util.*;

public class Testloop {
    public static void main(String args[]) {

        ArrayList<String> mylist = new ArrayList<>();

        mylist.add("Indor");
        mylist.add("Delhi");
        mylist.add("Mumbai");
        mylist.add("Raipur");

        for (String S : mylist) {
            System.out.println(S);
        }
    }
}