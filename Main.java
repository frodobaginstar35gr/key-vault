import java.util.ArrayList;

public class Main {
  public static void main(String[] args) {
    String attack = "attack at dawn";
    System.out.println(attack);

    Key newKey = new Key("payments-key", 1, true);
    System.out.println(newKey.getName());
    System.out.println(newKey.getVersion());
    System.out.println(newKey.isActive());

    Key key2 = new Key("customer-key", 1, true);
    Key key3 = new Key("database-key", 2, false);
    Key key4 = new Key("random-key", 1, true);

    ArrayList<Key> tmpStorage = new ArrayList<>();
    tmpStorage.add(newKey);
    tmpStorage.add(key2);
    tmpStorage.add(key3);
    System.out.println("Challenge");
    //System.out.println(tmpStorage.get(0).getName());
    for(Key k : tmpStorage) {
      if(k.isActive()) {
        System.out.println(k);
      }
    }
  }
}
