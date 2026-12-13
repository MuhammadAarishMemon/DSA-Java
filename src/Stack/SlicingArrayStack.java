package Stack;

public class SlicingArrayStack {
    private int size;
    private Object[]a;
    public SlicingArrayStack(int capacity){
        a=new Object[capacity];
    }

    public boolean isEmpty(){
        return(size==0);

    }
    int size(){
        return size;
    }

    public static ArrayStack[] slicing(ArrayStack stack) {  //slicing in 2 parts
        int size = stack.size();
        int mid = size / 2;

        ArrayStack s1 = new ArrayStack(mid);
        ArrayStack s2 = new ArrayStack(size - mid);

        for(int i = 0; i < mid; i++) {
            s1.push(stack.pop());
        }
        while(!stack.isEmpty()) {
            s2.push(stack.pop());
        }
        return new ArrayStack[]{s1, s2};
    }

// public static ArrayStack[] slicing(ArrayStack s) {  //slicing in n parts
//     int size = s.size();
//     int n = size;
//     ArrayStack[] slices = new ArrayStack[n];

//     for(int i = 0; i < n; i++) {
//         slices[i] = new ArrayStack(1);
//         slices[i].push(s.pop());
//     }
//     return slices;
// }

    public static void main(String[] args) {
        ArrayStack s=new ArrayStack(6);
        s.push(5);
        s.push(10);
        s.push(2);
        s.push(1);
        s.push(20);
        s.push(6);

        ArrayStack[] result = slicing(s);

        System.out.println("First stack:");

        while (!result[0].isEmpty()) {
            System.out.println(result[0].pop());
        }

        System.out.println("Second stack:");

        while (!result[1].isEmpty()) {
            System.out.println(result[1].pop());
        }
    }



}