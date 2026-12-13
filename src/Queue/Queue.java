package Queue;
// Queue Interface
interface Queue {

    int size();

    void add(Object obj);

    Object first();

    Object remove();


    String toString();
}