package guru.springframework;
import java.util.HashMap;
import java.util.Map;

public class Bank {

    private final Map<Pair, Integer> rateMap = new HashMap<>();

    Money reduce(Expression source, String toCurrency) {
        return source.reduce(this, toCurrency);
    }

    public int rate(String from, String to) {
        Integer rate = rateMap.get(new Pair(from, to));
        return rate != null ? rate : 1;
    }

    public void addRate(String from, String to, int rate) {
        rateMap.put(new Pair(from, to), rate);
    }
}
