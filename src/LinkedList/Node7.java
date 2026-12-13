package LinkedList;

class Student{
    String name;
    int id;

    Student(String name, int id){
        this.name=name;
        this.id=id;
    }
}

public class Node7 { //Student objects in node and searching their attributes
    Student data;
    Node7 next;


    Node7(Student data){
        this.data=data;
        this.next=null;
    }

    static public void SearchByID(Node7 start,int targetID)
    {

        Node7 p=start;
        while(p!=null){
            if(p.data.id==targetID){
                System.out.println("Student found!");
                System.out.println("Student ID:"+p.data.id);
                System.out.println("Student name:"+p.data.name);
                return;
            }
            p=p.next;
        }
        System.out.println("Student not found!");
        return;

    }

    static public void SearchByName(Node7 start,String targetName)
    {

        Node7 p=start;
        while(p!=null){
            if(p.data.name==targetName){
                System.out.println("Student found!");
                System.out.println("Student ID:"+p.data.id);
                System.out.println("Student name:"+p.data.name);
                return;
            }
            p=p.next;
        }
        System.out.println("Student not found!");
        return;

    }



    public static void main(String[] args) {

        Student s1=new Student("Aarish",46);
        Student s2=new Student("Faraz",03);
        Student s3=new Student("Muhammad",07);

        Node7 start=new Node7(s1);
        Node7 p=start;
        p.next= new Node7(s2);
        p=p.next;
        p.next=new Node7(s3);
        p=p.next;

        SearchByName(start,"Faraz");
        SearchByID(start, 46);




    }
}