import java.util.Scanner;
import java.io.*;
import java.util.*;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n================ ГОЛОВНЕ МЕНЮ ================");
            System.out.println("1. Перше завдання");
            System.out.println("2. Друге завдання");
            System.out.println("0. Вихід з програми");
            System.out.print("Оберіть номер завдання: ");


            if (!scanner.hasNextInt()) {
                System.out.println("Будь ласка, введіть число!");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    task1();
                    break;
                case 2:
                    task2();
                    break;
                case 0:
                    System.out.println("Роботу програми завершено.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Невірний пункт меню! Спробуйте ще раз.");
            }
        }
    }
    static void task1() {

        BufferedReader console = new BufferedReader(new InputStreamReader(System.in));
        try {
            System.out.println("Input path to file:");
            String path = console.readLine();
            File start_file = new File(path);

            while (!start_file.exists()) {
                System.out.println("File not found! Try again:");
                path = console.readLine();
                start_file = new File(path);
            }

            BufferedReader reader = new BufferedReader(new FileReader(start_file));
            String line;
            ArrayList<String> words = new ArrayList<String>();
            while ((line = reader.readLine()) != null) {
                String[] LineWords = line.split("[^a-zA-Z]+");
                for (String w : LineWords) {
                    if (!w.isEmpty()) {
                        words.add(w);
                    }
                }
            }

            TreeMap<Character, Integer> letterCounts = new TreeMap<>();
            for (String word : words) {
                for (char ch : word.toCharArray()) {
                    letterCounts.put(ch, letterCounts.getOrDefault(ch, 0) + 1);
                }
            }

            for (Map.Entry<Character, Integer> entry : letterCounts.entrySet()) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }

            ArrayList<String> uniqueWords = new ArrayList<>();

            for (String word : words) {
                HashSet<Character> chars = new HashSet<>();
                for (char ch : word.toCharArray()) {
                    chars.add(ch);
                }

                if (chars.size() == word.length()) {
                    uniqueWords.add(word);
                }

            }

            Collections.sort(uniqueWords);


            reader.close();

            System.out.println("Input output file path:");
            String outPath = console.readLine();
            File end_file = new File(outPath);
            boolean append = false;
            boolean canWrite = true;

            if (!end_file.exists()) {
                System.out.println("File not exist. Do you wanna create? (1|0)");
                int decision = Integer.parseInt(console.readLine());
                if (decision == 1) {
                    end_file.createNewFile();
                } else {
                    System.out.println("Actions will not be saved!");
                    canWrite = false;
                }
            } else {
                System.out.println("File already exists. Overwrite (1) or append (2)?");
                int mode = Integer.parseInt(console.readLine());
                append = (mode == 2);
            }

            if (canWrite) {
                BufferedWriter writer = new BufferedWriter(new FileWriter(end_file, append));
                for (String w : uniqueWords) {
                    writer.write(w);
                    writer.newLine();
                }
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void task2() {
        BufferedReader console = new BufferedReader(new InputStreamReader(System.in));

        try {

            System.out.println("Input output file path:");
            String outPath = console.readLine();
            File outFile = new File(outPath);

            boolean append = false;
            boolean canWrite = true;

            if (!outFile.exists()) {
                System.out.println("File does not exist. Create it? (1 - yes, 0 - no):");
                int decision = Integer.parseInt(console.readLine());
                if (decision == 1) {
                    outFile.createNewFile();
                } else {
                    System.out.println("Operation cancelled.");
                    canWrite = false;
                }
            } else {
                System.out.println("File exists. Overwrite (1) or append (2)?");
                int mode = Integer.parseInt(console.readLine());
                append = (mode == 2);
            }

            if (canWrite) {
                BufferedWriter writer = new BufferedWriter(new FileWriter(outFile, append));
                System.out.println("Enter text (press Ctrl+Z and Enter on a new line to finish):");

                String line;
                while ((line = console.readLine()) != null) {
                    writer.write(line);
                    writer.newLine();
                }

                writer.close();
                System.out.println("Data saved successfully!");
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

