import java.util.Scanner;

public class StudentMain{
    public static void main(String args[]){

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter total number of students:");
        int n=sc.nextInt();

        Student[] s=new Student[n];

        for(int i=0;i<n;i++){
            System.out.println("\nEnter details of student "+(i+1)+":");
            System.out.println("Enter name of the student:");
            String name=sc.next();

            System.out.println("Enter Id of the student:");
            String id=sc.next();

            System.out.println("Enter marks of the student:");
            double marks=sc.nextDouble();

            s[i]=new Student(name,id,marks);
        }
        System.out.println("\n");

        for(int i=0;i<n;i++){
            s[i].display();
        }
        System.out.println("------------------------------------------");
        System.out.println("\nTotal number of students: "+Student.studentcount);
    }
}