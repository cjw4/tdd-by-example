package guru.springframework;

public class Pair {

  private final String from;
  private final String to;

  public Pair(String from, String to) {
      this.from = from;
      this.to = to;
  }

  public boolean equals(Object object) {
      if (this == object) return true;
      if (object == null || getClass() != object.getClass()) return false;
      Pair pair = (Pair) object;
      return from.equals(pair.from) && to.equals(pair.to);
  }

  @Override
  public int hashCode() {
      return 31 * from.hashCode() + to.hashCode();
  }
}
