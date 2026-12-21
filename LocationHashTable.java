import java.util.LinkedList;

public class LocationHashTable {

    private static class Entry {
        String key;
        Location value;

        Entry(String key, Location value) {
            this.key = key;
            this.value = value;
        }
    }

    private LinkedList<Entry>[] table;
    private int size;

    @SuppressWarnings("unchecked")
    public LocationHashTable(int capacity) {
        table = new LinkedList[capacity];

        for (int i = 0; i < capacity; i++) {
            table[i] = new LinkedList<>();
        }

        size = 0;
    }

    private int hash(String key) {
        return Math.floorMod(
            key.toLowerCase().hashCode(), table.length
        );
    }

    public void addLocation(Location location) {
        int index = hash(location.getName());

        for (Entry entry : table[index]) {
            if (entry.key.equalsIgnoreCase(location.getName())) {
                System.out.println("Location already exists.");
                return;
            }
        }

        table[index].add(
            new Entry(location.getName(), location)
        );

        size++;
        System.out.println("Location added successfully.");
    }

    public Location searchLocation(String name) {
        int index = hash(name);

        for (Entry entry : table[index]) {
            if (entry.key.equalsIgnoreCase(name)) {
                return entry.value;
            }
        }

        return null;
    }

    public boolean deleteLocation(String name) {
        int index = hash(name);

        java.util.Iterator<Entry> iterator =
            table[index].iterator();

        while (iterator.hasNext()) {
            Entry entry = iterator.next();

            if (entry.key.equalsIgnoreCase(name)) {
                iterator.remove();
                size--;
                System.out.println("Location deleted.");
                return true;
            }
        }

        System.out.println("Location not found.");
        return false;
    }

    public void displayHashTable() {
        for (int i = 0; i < table.length; i++) {
            System.out.print("Bucket " + i + ": ");

            for (Entry entry : table[i]) {
                System.out.print(entry.key + " -> ");
            }

            System.out.println("NULL");
        }

        System.out.println("Total locations: " + size);
        System.out.println(
            "Load Factor: " + (double) size / table.length
        );
    }
}