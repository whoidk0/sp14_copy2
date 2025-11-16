import java.io.*;

public class Main {
    public static void main(String[] args) {
        String outFile1 = "out1.txt";
        String outFile2 = "out2.txt";
        String inFile1 = "copy1.txt";
        String inFile2 = "copy2.txt";

        try {
            long startSync = System.currentTimeMillis();
            copyFile(outFile1, inFile1);
            copyFile(outFile2, inFile2);
            long endSync = System.currentTimeMillis();
            System.out.println("Синхронное копирование: " + (endSync - startSync) + " мс");

            long startAsync = System.currentTimeMillis();
            Thread thread1 = new Thread(() -> copyFile(outFile1, "copy_async1.txt"));
            Thread thread2 = new Thread(() -> copyFile(outFile2, "copy_async2.txt"));

            thread1.start();
            thread2.start();
            thread1.join();
            thread2.join();

            long endAsync = System.currentTimeMillis();
            System.out.println("Асинхронное копирование: " + (endAsync - startAsync) + " мс");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void copyFile(String source, String destination) {
        try (FileInputStream fis = new FileInputStream(source);
             FileOutputStream fos = new FileOutputStream(destination)) {

            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }
        } catch (IOException e) {
            System.err.println("Ошибка копирования: " + destination);
            e.printStackTrace();
        }
    }
}