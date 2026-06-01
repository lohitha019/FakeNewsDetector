public class NewsDetector {

    public static boolean isFakeNews(String news) {

        String[] fakeKeywords = {
            "shocking",
            "miracle",
            "secret",
            "unbelievable",
            "click here",
            "100% true"
        };

        news = news.toLowerCase();

        for(String keyword : fakeKeywords) {
            if(news.contains(keyword)) {
                return true;
            }
        }

        return false;
    }
}