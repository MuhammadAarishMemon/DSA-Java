package HahMaps;

import java.util.Map;

public class MatureHashTablee  {
    private Entry[]entries;
    private int size,used;
    private float loadFactor;
    private final Entry NILL=new Entry (null, null);


    public MatureHashTablee(int capacity, float loadFactor){
        entries=new Entry[capacity];
        this.loadFactor=loadFactor;
    }

    public MatureHashTablee(int capacity){
        this(capacity,0.75F);
    }

    public MatureHashTablee(){
        this(101);
    }

    private class Entry{
        Object key, value;
        Entry(Object key, Object value){
            this.key=key; this.value=value;
        }
    }





    public int size()
    {
        return size;
    }
    private int hash(Object key){
        if(key==null)throw new IllegalArgumentException();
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
        if(used>loadFactor*entries.length) rehash();
        int h=hash(key);
        for(int i=0;i<entries.length;i++){
            int j=(h+i)%entries.length;
            Entry entry=entries[j];
            if(entry==null){
                entries[j]=new Entry(key,value);
                ++size;
                ++used;
                return null;
            }
            if(entry==NILL)continue;
            if(entry.key.equals(key)){
                Object oldValue=entry.value;
                entries[j].value=value;
                return oldValue;

            }
        }return null;

    }

    public Object remove(Object key){
        int h=hash(key);
        for(int i=0;i<entries.length;i++){
            int j=(h+i)%entries.length;
            Entry entry=entries[j];
            if(entry==null)break;
            if(entry==NILL)continue;
            if(entry.key.equals(key)){
                Object oldValue=entry.value;
                entries[j]=NILL;
                --size;
                return oldValue;
            }



        }return null;
    }

    private void rehash(){
        Entry[]oldEntries=entries;
        entries=new Entry[2*oldEntries.length+1];
        for(int k=0;k<oldEntries.length;k++){
            Entry entry=oldEntries[k];
            if(entry==null || entry==NILL)continue;
            int h=hash(entry.key);
            for(int i=0;i<entries.length;i++){
                int j=(h+i)%entries.length;
                if(entries[j]==null){
                    entries[j]=entry;
                    break;
                }
            }
        }
        used=size;
    }
}
