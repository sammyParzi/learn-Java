import java.util.LinkedHashMap;

class Maps {
    public static void main(String[] args) {
        LinkedHashMap<Integer, String> mp = new LinkedHashMap<>();
        mp.put(1, "Anshu");
        mp.put(2, "Debo");
        mp.put(5, "Dips");
        System.out.println(mp.get(5));
        // Retrieving all the values
        //Collection<mp> values();
    }
}
