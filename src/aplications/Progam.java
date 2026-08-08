package aplications;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Progam {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String strpatch = sc.nextLine();
        File file = new File(strpatch);

        System.out.println("File: " + strpatch);
        System.out.println("Name: " + file.getName());
        System.out.println("Path: " + file.getAbsolutePath());
        System.out.println("Parent: " + file.getParent());
        try {
            System.out.println("Parent: " + file.getCanonicalPath());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

         try {
           Scanner sd = new Scanner(file);
            while (sc.hasNextLine()) {
             System.out.println(sc.nextLine());
          }
        }
         catch (Exception e) {//
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
