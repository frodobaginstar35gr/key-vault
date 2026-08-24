

public class Key {
  private String name;
  private int version;
  private boolean active;

  public Key(String name, int version, boolean active) {
    this.name = name;
    this.version = version;
    this.active = active;
  }
  
    public String getName() {
      return this.name;
    }

    public int getVersion() {
      return this.version;
    }

    public boolean isActive() {
      return this.active;
    }

    public String toString() {
      return this.name + " " + this.version + " " + "active=" + this.active;
    }
}
