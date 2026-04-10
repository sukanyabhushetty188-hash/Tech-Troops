
import java.util.Scanner;

public class TextSimilarity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first String");
        String str1 = sc.nextLine();
        System.out.println("Enter the second String");
        String str2 = sc.nextLine();
        

        // 1. Handle the "Empty Strings" case from your requirement
        if (str1.isEmpty() && str2.isEmpty()) {
            System.out.println("Result: 0");
            return;
        }

        // 2. Find the maximum length and the minimum length
        int maxLength = Math.max(str1.length(), str2.length());
        int minLength = Math.min(str1.length(), str2.length());
        
        int matches = 0;

        // 3. Loop through and compare characters
        for (int i = 0; i < minLength; i++) {
            if (str1.charAt(i) == str2.charAt(i)) {
                matches++;
            }
        }

        // 4. Calculate the ratio
        
        double result = (double) matches / maxLength;

        System.out.println("Similarity Output: " + result);
        
        sc.close();
    }
}
