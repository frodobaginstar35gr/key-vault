import java.util.HashMap;

public class KeyVault{

  private HashMap<String, Key> keys = new HashMap<>();


  public void addKey(Key key) {
    keys.put(key.getName(), key);
  }

  public Key get(String keyName) {
    Key key = keys.get(keyName);
    if (key == null) {
      throw new IllegalArgumentException("No Key Found with name: " + keyName);
    }
    return key;
  }

  public boolean containsKey(String keyName) {
    Key key = keys.get(keyName);
    if (key == null) {
      return false;
    }
    return true;
  }

  

  
}
