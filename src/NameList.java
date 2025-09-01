import java.util.ArrayList;
import java.util.List;
public class NameList {
    public static void main(String[] args) {

        List<String> names = new ArrayList<>();

        names.add("Ana");
        names.add("Luis");
        names.add("María");
        names.add("Carlos");
        names.add("Sofía");
        names.add("Javier");

        for (int i = 0; i < names.size(); i++) {
            System.out.println(names.get(i));
        }

        for (String name : names) {
            System.out.println(name);
        }

        int i = 0;
        while (i < names.size()) {
            System.out.println(names.get(i));
            i++;
        }
    }
}











