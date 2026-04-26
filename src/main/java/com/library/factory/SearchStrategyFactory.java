package main.java.com.library.factory;
import main.java.com.library.strategy.*;

public class SearchStrategyFactory {

    public static SearchStrategy getStrategy(String type) {
        switch (type) {
            case "TITLE": return new TitleSearchStrategy();
            case "AUTHOR": return new AuthorSearchStrategy();
            case "ISBN": return new IsbnSearchStrategy();
            default: throw new IllegalArgumentException("Invalid search type");
        }
    }
}