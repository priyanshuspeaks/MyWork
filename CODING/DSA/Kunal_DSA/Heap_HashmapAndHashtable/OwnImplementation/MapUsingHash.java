package DSA.Kunal_DSA.Heap_HashmapAndHashtable.OwnImplementation;

public class MapUsingHash {

    private Entity[] entities;

    public MapUsingHash() {
        entities = new Entity[100];
    }

    public void put(String key, String value) {
        int hash = Math.abs(key.hashCode() % entities.length);
        entities[hash] = new Entity(key, value); // overrides if hash collides
    }

    public String get(String key) {
        int hash = Math.abs(key.hashCode() % entities.length);
        if (entities[hash] != null && entities[hash].key.equals(key)) {
            return entities[hash].value;
        }
        return null;
    }

    public void remove(String key) {
        int hash = Math.abs(key.hashCode() % entities.length);
        if (entities[hash] != null && entities[hash].key.equals(key)) {
            entities[hash] = null;
        }
    }

    // Inner class representing a Key-Value pair
    private static class Entity {
        String key;
        String value;

        public Entity(String key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    public static void main(String[] args) {
        MapUsingHash map = new MapUsingHash();

        map.put("Mango", "King of fruits");
        map.put("Apple", "Sweet red fruit");
        map.put("Banana", "Yellow fruit");

        // Testing get()
        System.out.println("Get Mango: " + map.get("Mango"));
        System.out.println("Get Apple: " + map.get("Apple"));

        // Testing remove()
        map.remove("Apple");
        System.out.println("Get Apple after remove: " + map.get("Apple")); // null
        System.out.println("Get Unknown: " + map.get("Guava"));             // null
    }
}
