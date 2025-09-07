import java.util.ArrayList;
import java.util.ListIterator;

class ListIteration{
    public static void main(String[] args) {
        ArrayList<String> arr = new ArrayList<String>();
        arr.add("Anshu");
        arr.add("Dips");
        arr.add("Debo");
        arr.add("Priya");
        // Forward Iteration
        ListIterator<String> it = arr.listIterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();
        //Backward Iteration
        while (it.hasPrevious()) {
            System.out.print(it.previous() + " ");
        }
        System.out.println();
        System.out.println(arr.hashCode());
    }
}