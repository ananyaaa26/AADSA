public class Student {

    String name;
    int rollNo;
    int marks;
    Student(){
        name = "null";
        rollNo = 0;
        marks = 0;
    }
    Student(String name){
        this.name = name;
        rollNo = 0;
        marks = 0;
    }

    Student(String name,int rollNo,int marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Saumya");
        Student s3 = new Student("Ananya",1690,85);

        System.out.println(s1.name+s1.rollNo+s1.marks);
        System.out.println(s2.name+s2.rollNo+s2.marks);
        System.out.println(s3.name+s3.rollNo+s3.marks);

    }
}

