import java.io.FileOutputStream;

class OutFile{
    public static void main(String[] args) throws Exception {
        // write to file
        FileOutputStream out = new FileOutputStream("Candidates.txt");
        String data = "Let's see write a file.";
        byte[] arr = data.getBytes();
        out.write(arr);
        out.close();
    }
}