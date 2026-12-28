import java.util.*;
public class StringBuilderBasics {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the String : ");
        String input = sc.nextLine();
        StringBuilder sb = new StringBuilder(input);
        // 1. Display original string
        System.out.println("Original String is : " + sb);
        // 2. Get character at an index
        System.out.print("Enter index to get character: ");
        int getIndex = sc.nextInt();
        System.out.println("Character: " + sb.charAt(getIndex));
        // 3. Replace character
        System.out.print("Enter index to replace: ");
        int replaceIndex = sc.nextInt();
        System.out.print("Enter new character: ");
        char newChar = sc.next().charAt(0);
        sb.setCharAt(replaceIndex, newChar);
        System.out.println("After replacement: " + sb);
        // 4. Insert character
        System.out.print("Enter index to insert: ");
        int insertIndex = sc.nextInt();
        System.out.print("Enter character to insert: ");
        char insertChar = sc.next().charAt(0);
        sb.insert(insertIndex, insertChar);
        System.out.println("After insertion: " + sb);
        // 5. Delete characters
        System.out.print("Enter starting index to delete: ");
        int start = sc.nextInt();
        System.out.print("Enter ending index to delete: ");
        int end = sc.nextInt();
        sb.delete(start, end);
        System.out.println("After deletion: " + sb);
        // 6. Append a string
        sc.nextLine(); // Consume newline
        System.out.print("Enter string to append: ");
        String appendString = sc.nextLine();
        sb.append(appendString);
        System.out.println("After appending: " + sb);
        // 7. Display final length
        System.out.println("Final String: " + sb);
        System.out.println("Final Length: " + sb.length());
        sc.close();
    }
}
