import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class DiaryEntry {
    private String title;
    private String content;
    private String date;

    public DiaryEntry(String title, String content) {
        this.title = title;
        this.content = content;
        this.date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"));
    }

    public String getTitle() { return title; }
    public String getContent() { return content; }
    public String getDate() { return date; }

    public void setTitle(String title) { this.title = title; }
    public void setContent(String content) { this.content = content; }

    @Override
    public String toString() {
        return title + " (" + date + ")";
    }
}

class DiaryManager {
    private List<DiaryEntry> entries = new ArrayList<>();
    private final String filename = "diary.txt";

    public void addEntry(String title, String content) {
        entries.add(new DiaryEntry(title, content));
        saveToFile();
    }

    public void listEntries() {
        if (entries.isEmpty()) {
            System.out.println("No diary entries yet.");
            return;
        }
        for (int i = 0; i < entries.size(); i++) {
            System.out.println((i + 1) + ". " + entries.get(i));
        }
    }

    public void viewEntry(int index) {
        if (index < 1 || index > entries.size()) {
            System.out.println("Invalid entry number.");
            return;
        }
        DiaryEntry e = entries.get(index - 1);
        System.out.println("\nTitle: " + e.getTitle());
        System.out.println("Date : " + e.getDate());
        System.out.println("Content:\n" + e.getContent());
    }

    public void deleteEntry(int index) {
        if (index < 1 || index > entries.size()) {
            System.out.println("Invalid entry number.");
            return;
        }
        entries.remove(index - 1);
        saveToFile();
    }

    public void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            for (DiaryEntry e : entries) {
                pw.println(e.getTitle() + "|" + e.getDate() + "|" + e.getContent().replace("\n", "\\n"));
            }
        } catch (IOException ex) {
            System.out.println("Error saving diary: " + ex.getMessage());
        }
    }

    public void loadFromFile() {
        entries.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length == 3) {
                    entries.add(new DiaryEntry(p[0], p[2].replace("\\n", "\n")));
                }
            }
        } catch (IOException ex) {
            // ignore if file not found
        }
    }
}

public class Simple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DiaryManager diary = new DiaryManager();
        diary.loadFromFile();

        while (true) {
            System.out.println("\n--- Simple Diary ---");
            System.out.println("1. Add Entry");
            System.out.println("2. List Entries");
            System.out.println("3. View Entry");
            System.out.println("4. Delete Entry");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.println("Content (end with '::end'):");
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = sc.nextLine();
                        if (line.equals("::end")) break;
                        sb.append(line).append("\n");
                    }
                    diary.addEntry(title, sb.toString().trim());
                    break;
                case 2:
                    diary.listEntries();
                    break;
                case 3:
                    System.out.print("Enter entry number: ");
                    diary.viewEntry(sc.nextInt());
                    sc.nextLine();
                    break;
                case 4:
                    System.out.print("Enter entry number: ");
                    diary.deleteEntry(sc.nextInt());
                    sc.nextLine();
                    break;
                case 5:
                    System.out.println("Exiting... Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
