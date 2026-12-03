import java.util.Scanner;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BalanceHTMLTags {
    public static boolean isBalancedHTML(String html) {
        Stack<String> stack = new Stack<>();
        Pattern pattern = Pattern.compile("<[^>]+>");
        Matcher matcher = pattern.matcher(html);

        while (matcher.find()) {
            String tag = matcher.group();

            if (tag.equals("<p>") || tag.equals("<b>") || tag.equals("<i>") || tag.equals("<u>")) {
                stack.push(tag);
            } else if (tag.equals("</p>") || tag.equals("</b>") || tag.equals("</i>") || tag.equals("</u>")) {
                if (stack.isEmpty()) {
                    return false;
                }
                String top = stack.pop();
                String expectedClosing = "</" + top.substring(1);
                if (!tag.equals(expectedClosing)) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();

        if (isBalancedHTML(input)) {
            System.out.println("Balance");
        } else {
            System.out.println("Not balance");
        }
    }
}
