import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class SeekPosition2 {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            try {
                int seek = 0;
                int character = 10;
                System.out.println("Enter File Path:");

                String filePath = sc.nextLine();
                Path folder = Paths.get(filePath);

                if(!Files.exists(folder)){
                    System.out.println("Folder doesn't exists.");
                    return;
                }

                System.out.println("Enter the position:");
                try{
                    seek = sc.nextInt();
                    if (seek < 1){
                        throw new IllegalStateException("Number should be greater than 0.");
                    }
                    System.out.println("Enter the character:");
                    character = sc.nextInt();
                    if (character < 1){
                        throw new IllegalStateException("Number should be greater than 0");
                    }
                }catch (IllegalArgumentException e){
                    System.out.println(e);
                    sc.nextLine();
                }

                System.out.println(new String(readCharsFromFile(filePath, seek, character)));


            } catch (IOException e) {
                e.printStackTrace();
            }
        }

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
