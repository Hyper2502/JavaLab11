import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.FileTime;
import java.sql.Struct;
import java.util.*;

public class FileAnalyze {

    public static String getExtension(String filename){
        int lastDot = filename.lastIndexOf(".");
        if (lastDot == -1 || lastDot == 0 || lastDot == filename.length() - 1){
            return "No Extension";
        }
        return  filename.substring(lastDot + 1 ).toLowerCase();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter a folder path:  ");

        String inputPath = input.nextLine();
        Path folder = Paths.get(inputPath);

        if (!Files.exists(folder) || !Files.isDirectory(folder)) {
            System.out.println("This is not a valid folder!");
            return;
        }
        try {
            DirectoryStream<Path> stream = Files.newDirectoryStream(folder);
            ArrayList<Path> fileList = new ArrayList<>();

            for (Path path : stream) {
                if (Files.isRegularFile(path)) {
                    fileList.add(path);
                }
            }

            Map<String, Integer> TypeCount = new HashMap<>();
            for (Path file: fileList){
                String ext = getExtension(file.getFileName().toString());
                TypeCount.merge(ext, 1, Integer::sum);
            }

            System.out.println(TypeCount);
            System.out.println("File Type Summary:");
            TypeCount.entrySet()
                    .stream()
                    .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                    .forEach(e -> System.out.println("." + e.getKey() + ": " + e.getValue()));
        } catch (IOException e) {
            System.out.println("An error occurred while reading the folder!");
        }
    } }




