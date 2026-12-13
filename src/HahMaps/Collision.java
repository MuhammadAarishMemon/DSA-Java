package HahMaps;

class Country {
    String name;
    String language;
    int population;

    Country(String n, String l, int p) {
        name = n;
        language = l;
        population = p;
    }

    public String toString() {
        return name + " " + language + " " + population;
    }
}

public class Collision {

    class Entry {
        Object key, value;

        Entry(Object k, Object v) {
            key = k;
            value = v;
        }
    }

    Entry[] entries = new Entry[11];

    // All keys get index 5
    int hash(Object key) {
        return 5;
    }

    public void put(Object key, Object value) {
        int h = hash(key);

        entries[h] = new Entry(key, value);

        System.out.println(key + " stored at index " + h);
    }

    public Object get(Object key) {
        int h = hash(key);

        if (entries[h] != null &&
                entries[h].key.equals(key)) {
            return entries[h].value;
        }

        return null;
    }

    public static void main(String[] args) {

        Country c1 = new Country("Pakistan", "Urdu", 300000);
        Country c2 = new Country("India", "Hindi", 400000);
        Country c3 = new Country("Turkey", "Turkish", 100000);

        Collision h1 = new Collision();

        h1.put("PK", c1);
        h1.put("IN", c2);
        h1.put("TK", c3);

        System.out.println(h1.get("PK"));
        System.out.println(h1.get("IN"));
        System.out.println(h1.get("TK"));
    }
}