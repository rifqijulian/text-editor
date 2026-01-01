import java.util.Scanner;
import java.util.Stack;

public class TextEditor {

    private static Stack<String> undoStack = new Stack<>();
    private static Stack<String> redoStack = new Stack<>();
    private static String text = "";

    // Menambahkan teks
    public static void write(String newText) {
        undoStack.push(text);
        text += newText;
        redoStack.clear();
    }

    // Undo teks
    public static void undo() {
        if (!undoStack.isEmpty()) {
            redoStack.push(text);
            text = undoStack.pop();
        } else {
            System.out.println("Tidak ada undo.");
        }
    }

    // Redo teks
    public static void redo() {
        if (!redoStack.isEmpty()) {
            undoStack.push(text);
            text = redoStack.pop();
        } else {
            System.out.println("Tidak ada redo.");
        }
    }

    // Menampilkan teks
    public static void show() {
        System.out.println("Isi teks:");
        System.out.println(text);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Text Editor ===");
            System.out.println("1. Write");
            System.out.println("2. Undo");
            System.out.println("3. Redo");
            System.out.println("4. Show");
            System.out.println("0. Exit");
            System.out.print("Pilih menu: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Masukkan teks: ");
                    String input = scanner.nextLine();
                    write(input);
                    break;
                case 2:
                    undo();
                    break;
                case 3:
                    redo();
                    break;
                case 4:
                    show();
                    break;
                case 0:
                    System.out.println("Keluar...");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (choice != 0);

        scanner.close();
    }
}
