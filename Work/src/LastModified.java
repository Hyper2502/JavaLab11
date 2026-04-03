import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.FileTime;
import java.util.*;

public class LastModified {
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
            for (int i = 0; i < fileList.size() - 1; i++) {
                for (int j = i + 1; j < fileList.size(); j++) {
                    FileTime time1 = Files.getLastModifiedTime(fileList.get(i));
                    FileTime time2 = Files.getLastModifiedTime(fileList.get(j));
                    if (time2.toMillis() > time1.toMillis()) {

                        Path temp = fileList.get(i);
                        fileList.set(i, fileList.get(j));
                        fileList.set(j, temp);
                    }
                }
            }
            System.out.println("Files in folder and last modified time:");
            for (Path file : fileList) {
                FileTime time = Files.getLastModifiedTime(file);
                System.out.println(file.getFileName() + " ---- " +  time);
            }
        } catch (IOException e) {
            System.out.println("An error occurred while reading the folder!");
        }
    } }

/*
What is the output?
Enter a folder path:  /home/jsalazar/Desktop/Pycharm/pycharm-2025.2.4/
Files in folder and last modified time:
Install-Linux-tar.txt ---- 1970-01-21T09:13:33Z
build.txt ---- 1970-01-21T09:13:33Z
product-info.json ---- 1970-01-21T09:13:33Z

 */