import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== FAKE NEWS DETECTOR =====");
        System.out.print("Enter News Headline: ");

        String news = sc.nextLine();

        boolean result = NewsDetector.isFakeNews(news);

        if(result) {
            System.out.println("Potential Fake News Detected");
        } else {
            System.out.println("Likely Real News");
        }

        sc.close();
    }
}