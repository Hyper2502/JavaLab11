import java.io.IOException;
import java.io.RandomAccessFile;  // ADD THIS IMPORT

public class randomlol {
    public static void main(String[] args) {
        try {
            String filePath = "/home/jsalazar/Documents/grah/source.txt";

            System.out.println(new String(readCharsFromFile(filePath, 1, 5)));

            writeData(filePath, "Data", 5);

            appendData(filePath, "LearnJava");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    private static void appendData(String filePath, String data) throws IOException {
        RandomAccessFile raFile = new RandomAccessFile(filePath, "rw");  // CHANGED
        raFile.seek(raFile.length());
        System.out.println("current pointer = " + raFile.getFilePointer());
        raFile.write(data.getBytes());
        raFile.close();
    }


    private static void writeData(String filePath, String data, int seek) throws IOException {
        RandomAccessFile file = new RandomAccessFile(filePath, "rw");  // CHANGED
        file.seek(seek);
        file.write(data.getBytes());
        file.close();
    }

    private static byte[] readCharsFromFile(String filePath, int seek, int chars) throws IOException {
        RandomAccessFile file = new RandomAccessFile(filePath, "r");  // CHANGED
        file.seek(seek);
        byte[] bytes = new byte[chars];
        file.read(bytes);
        file.close();
        return bytes;
    }
}

/*
What is the output of RandomAccessFile?
BCDED
current pointer = 27
What are the advantages of using the RandomAccessFile class in Java compared to other file classes?
It is non-sequential meaning that you can move forward or back in the file whenever you want,
You can print and write in the file
A File pointer that tracks where are you at in the file.


 */