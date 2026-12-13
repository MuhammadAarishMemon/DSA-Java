package HahMaps;

public class LinearProbing{
    private class Entry{
        Object key, value;
        Entry(Object key, Object value){
            this.key=key; this.value=value;
        }
    }

    private int size;
    private Entry[]entries=new Entry[11];
    Entry NILL=new Entry (null, null); //new line

    public int size()
    {
        return size;
    }
    int hash(Object key){
        return(key.hashCode()& 0x7FFFFFFF)%entries.length;


    }
    public  Object get(Object key){
        int h=hash(key);
        for(int i=0;i<entries.length;i++){
            int j=(h+i)%entries.length;
            Entry entry=entries[j];
            if(entry==null)break;
            if(entry==NILL)continue;
            if(entry.key.equals(key))
                return entry.value;
        }
        return null;

    }

    public Object put(Object key, Object value){
        int h=hash(key);
        for(int i=0;i<entries.length;i++){
            int j=(h+i)%entries.length;
            Entry entry=entries[j];
            if(entry==null){
                entries[j]=new Entry(key,value);
                ++size;
                return null;
            }
        }throw new IllegalStateException("Table full");

    }

    public Object remove(Object key){
        int h=hash(key);
        for(int i=0;i<entries.length;i++){
            int j=(h+i)%entries.length;
            Entry entry=entries[j];
            if(entry==null)break;
            if(entry==NILL)continue;
            if(entry.key.equals(key)){
                Object temp=entry.value;
                entries[j]=NILL;
                --size;
                return temp;
            }



        }return null;
    }

    public static void main(String[] args){

        // Create Country objects
        Country c1 = new Country("Pakistan", "Urdu", 240);
        Country c2 = new Country("India", "Hindi", 1400);
        Country c3 = new Country("Turkey", "Turkish", 85);
        Country c4 = new Country("Japan", "Japanese", 125);
        Country c5 = new Country("China", "Chinese", 1400);

        // Create HashTable
        LinearProbing h1 = new LinearProbing();

        // ---------------- PUT ----------------
        h1.put("PK", c1);
        h1.put("IN", c2);
        h1.put("TK", c3);
        h1.put("JP", c4);
        h1.put("CN", c5);



        // ---------------- SIZE ----------------
        System.out.println("Size = " + h1.size());

        // ---------------- GET ----------------
        System.out.println("\nGetting PK:");
        System.out.println(h1.get("PK"));

        System.out.println("\nGetting IN:");
        System.out.println(h1.get("IN"));

        // ---------------- HASH ----------------
        System.out.println("\nHash index of PK:");
        System.out.println(h1.hash("PK"));

        System.out.println("\nHash index of IN:");
        System.out.println(h1.hash("IN"));

        // ---------------- REMOVE ----------------
        System.out.println("\nRemoving TK:");
        System.out.println(h1.remove("TK"));


        // Check size again
        System.out.println("Size = " + h1.size());

        // Try to get removed country
        System.out.println("\nTrying to get TK:");
        System.out.println(h1.get("TK"));

    }
}
