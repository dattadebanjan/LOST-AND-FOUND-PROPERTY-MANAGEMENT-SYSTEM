import java.util.*;

abstract class Item {
    private String id, name, location;
    private boolean claimed;

    Item(String id, String name, String location) {
        this.id = id;
        this.name = name;
        this.location = location;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public boolean isClaimed() { return claimed; }
    public void markClaimed() { this.claimed = true; }

    public abstract boolean verifyProof(String proof);

    @Override
    public String toString() {
        return id + " | " + name + " @ " + location + " | Claimed: " + claimed;
    }
}

class Electronics extends Item {
    private String serialNo;

    Electronics(String id, String name, String location, String serialNo) {
        super(id, name, location);
        this.serialNo = serialNo;
    }

    @Override
    public boolean verifyProof(String proof) {
        return serialNo.equalsIgnoreCase(proof);
    }
}

class Document extends Item {
    private String ownerName;

    Document(String id, String name, String location, String ownerName) {
        super(id, name, location);
        this.ownerName = ownerName;
    }

    @Override
    public boolean verifyProof(String proof) {
        return ownerName.equalsIgnoreCase(proof);
    }
}

class LostAndFound {
    private List<Item> items = new ArrayList<>();

    public void addItem(Item item) { items.add(item); }

    public void showItems() {
        for (Item i : items) System.out.println(i);
    }

    public boolean claimItem(String id, String proof) {
        for (Item i : items) {
            if (i.getId().equalsIgnoreCase(id) && !i.isClaimed() && i.verifyProof(proof)) {
                i.markClaimed();
                return true;
            }
        }
        return false;
    }
}

public class Main {
    public static void main(String[] args) {
        LostAndFound app = new LostAndFound();
        app.addItem(new Electronics("1", "iPhone", "Library", "SN123"));
        app.addItem(new Document("2", "ID Card", "Canteen", "Rohan"));

        app.showItems();
        System.out.println("Claim 1 success: " + app.claimItem("1", "sn123"));
        System.out.println("Claim 2 wrong proof: " + app.claimItem("2", "WrongName"));
        app.showItems();
    }
}
