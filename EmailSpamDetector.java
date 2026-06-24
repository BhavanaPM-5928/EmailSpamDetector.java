import java.util.Scanner;

public class EmailSpamDetector {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] spamWords = {
            "win",
            "prize",
            "lottery",
            "free",
            "offer",
            "click",
            "urgent",
            "money",
            "congratulations",
            "reward"
        };

        System.out.println("===== EMAIL SPAM DETECTOR =====");
        System.out.println("Enter Email Content:");

        String email = sc.nextLine().toLowerCase();

        int spamScore = 0;

        System.out.println("\nDetected Spam Keywords:");

        for (String word : spamWords) {

            if (email.contains(word)) {

                System.out.println("✓ " + word);
                spamScore++;
            }
        }

        System.out.println("\nSpam Score: " + spamScore);

        if (spamScore >= 3) {
            System.out.println("Result: SPAM EMAIL 🚫");
        }
        else {
            System.out.println("Result: SAFE EMAIL ✅");
        }

        sc.close();
    }
}
