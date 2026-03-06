public class Student{

    private String name;
    private String id;
    private double marks;
    static int studentcount=0;
    final String course_name="Java Programming";

    Student(){
        name="";
        id="";
        marks=0.0;
        studentcount++;
    }

    Student(String name, String id, double marks){
        this.name=name;
        this.id=id;
        this.marks=marks;
        studentcount++;
    }

    public void calGrade(){
        if (marks>=90)
            System.out.println("Grade A");
        else if (marks>=80)
            System.out.println("Grade B");
        else if (marks>=65)
            System.out.println("Grade C");
        else if (marks>=50)
            System.out.println("Grade D");
        else
            System.out.println("Grade F");
    }

    public void display(){
        System.out.println("------------------------------------------");
        System.out.println("Name of the student: "+name);
        System.out.println("ID of the student: "+id);
        System.out.println("Marks of the student: "+marks);
        System.out.print("Grade received by the student: ");
        calGrade();
    }
}

