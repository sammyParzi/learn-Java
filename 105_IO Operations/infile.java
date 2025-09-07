import java.io.FileInputStream;
import java.io.FileReader;

class InFile {
    public static void main(String[] args) throws Exception{
        // read from file using InputStream
        FileInputStream infile = new FileInputStream("Candidates.txt");
        int i = infile.read();
        while (i != -1) {
            System.out.println((char) i);
            i = infile.read();
        }
        infile.close();

        // read from file using FileReader
        FileReader file = new FileReader("Candidates.txt");
        int iread = file.read();
        while (iread != -1) {
            System.out.println((char)iread);
            iread = file.read();
        }
    }
}
