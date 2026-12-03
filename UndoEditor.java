import java.util.Scanner;
import java.util.Stack;

public class UndoEditor {
    private Stack<String> textStack;
    private Stack<String> undoStack;

    public UndoEditor() {
        textStack = new Stack<>();
        undoStack = new Stack<>();
    }

    public void addText(String word) {
        textStack.push(word);
    }

    public String undo() {
        if (textStack.isEmpty()) {
            return null;
        }
        String removed = textStack.pop();
        undoStack.push(removed);
        return removed;
    }

    public void displayUndoHistory() {
        System.out.println("Undo history:");
        for (int i = 0; i < undoStack.size(); i++) {
            System.out.print(undoStack.get(i));
            if (i < undoStack.size() - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    public void displayFinalSentence() {
        System.out.println("Final sentence:");
        for (int i = 0; i < textStack.size(); i++) {
            System.out.print(textStack.get(i));
            if (i < textStack.size() - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UndoEditor editor = new UndoEditor();

        while (scanner.hasNextLine()) {
            String word = scanner.nextLine().trim();

            if (word.equals("EXIT")) {
                break;
            } else if (word.equalsIgnoreCase("UNDO")) {
                if (editor.undo() == null) {
                    System.out.println("Nothing to undo.");
                }
            } else if (!word.isEmpty()) {
                editor.addText(word);
            }
        }

        editor.displayFinalSentence();
        editor.displayUndoHistory();
    }
}
