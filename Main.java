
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

    KeyVault vault = new KeyVault();

    vault.addKey(key2);

    System.out.println(vault.get("customer-key"));


    System.out.println(vault.containsKey("customer-key"));
    System.out.println(vault.containsKey("random-key"));

  }
}
