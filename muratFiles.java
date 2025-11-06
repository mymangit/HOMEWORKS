package kz.kaznu;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class muratFiles {
    public static void main(String[] args) {
        String path = "/home/myman/Desktop/MyDuties";
        File folder = new File(path);

        File[] files = folder.listFiles();
        for (File file : files) {
            System.out.println(file.getName());
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("Choose the file: ");
        String name = scanner.nextLine();
        if (!name.contains(".txt"))
            name += ".txt";

        try(BufferedInputStream in = new BufferedInputStream(new FileInputStream(new File(path, name)));
            BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(new File(path, name), true))) {
            int n = in.read();
            System.out.println("\n----------------------------------");
            while (n != -1) {
                System.out.print((char)n);
                n = in.read();
            }
            System.out.println("\n----------------------------------");

            System.out.println("Type text to add it into the file ->");
            String text = scanner.nextLine();
            scanner.close();
            byte[] buffer = text.getBytes(StandardCharsets.UTF_8);
            out.write(buffer);
        } catch (IOException e) {
            e.printStackTrace();
        }
        try(BufferedInputStream in = new BufferedInputStream(new FileInputStream(new File(path, name)))) {
            int n = in.read();
            System.out.println("\n----------------------------------");
            while (n != -1) {
                System.out.print((char)n);
                n = in.read();
            }
            System.out.println("\n----------------------------------");
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
