import java.io.*;

public class FileWordCounter {
    public static void main(String[] args) {

        if (args.length != 1) {
            System.out.println("Usage: java FileWordCounter <file_path>");
            return;
        }

        String filePath = args[0];
        int lineCount = 0, wordCount = 0, charCount = 0;

        try (FileInputStream fis = new FileInputStream(filePath)) {

            int ch;
            boolean inWord = false;

            while ((ch = fis.read()) != -1) {
                charCount++;

                if (ch == '\n')
                    lineCount++;

                if (Character.isWhitespace(ch)) {
                    inWord = false;
                } else {
                    if (!inWord) {
                        wordCount++;
                        inWord = true;
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading file");
            return;
        }

        System.out.println("Lines: " + lineCount);
        System.out.println("Words: " + wordCount);
        System.out.println("Characters: " + charCount);
    }
}
