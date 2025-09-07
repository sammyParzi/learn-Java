import java.io.FileReader;
import java.io.IOException;

class FinalMarks {
    public static void main(String[] args) throws IOException {
        // add marks and store
        FileReader file = new FileReader("term1.txt");
        int iread = file.read();
        while (iread != -1) {
            System.out.println((char)iread);
            iread = file.read();
        }
    }
}
