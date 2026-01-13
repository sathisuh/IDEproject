import java.util.ArrayList;

public class Cases {
    public static void main(String[] args) {
        ArrayList<String>names = new ArrayList<>();
        names.add("sathish");
        names.add("vijay");
       names.set(0,"kumar");
        for (int i = 0; i < names.size(); i++) {
            System.out.println(names.get(i));

        }

    }
}
