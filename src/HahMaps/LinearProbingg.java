package HahMaps;

public class LinearProbingg {

    class Entry {
        Object key, value;

        Entry(Object k, Object v) {
            key = k;
            value = v;
        }
    }

    Entry[] entries = new Entry[11];

    // Every key gets index 5
    int hash(Object key) {
        return 5;
    }

    // Linear Probing
    public void put(Object key, Object value) {

        int h = hash(key);

        for (int i = 0; i < entries.length; i++) {

            int j = (h + i) % entries.length;

            if (entries[j] == null) {
                entries[j] = new Entry(key, value);

                System.out.println(key + " stored at index " + j);
                return;
            }
        }
    }

    public Object get(Object key) {

        int h = hash(key);

        for (int i = 0; i < entries.length; i++) {

            int j = (h + i) % entries.length;

            if (entries[j] == null)
                return null;

            if (entries[j].key.equals(key))
                return entries[j].value;
        }

        return null;
    }

    public static void main(String[] args) {

        Country c1 = new Country("Pakistan", "Urdu", 300000);
        Country c2 = new Country("India", "Hindi", 400000);
        Country c3 = new Country("Turkey", "Turkish", 100000);

        LinearProbingg h1 = new LinearProbingg();

        h1.put("PK", c1);
        h1.put("IN", c2);
        h1.put("TK", c3);

        System.out.println(h1.get("PK"));
        System.out.println(h1.get("IN"));
        System.out.println(h1.get("TK"));
    }
}