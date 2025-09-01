import java.util.ArrayList;

import java.util.List;
public class DemoList {

    public static void main(String[] args) {

        List<Integer> numeros = new ArrayList<>();

        numeros.add(56);
        numeros.add(18);
        numeros.add(12);
        numeros.add(21);
        numeros.add(79);
        numeros.add(93);

        int suma = 0;

        for (int num : numeros) {
            suma += num;
        }

        System.out.println("La suma de los números es: " + suma);
    }
}





