import java.util.*;
class Student
{
    private int sid;
    private String sname;
    private int smarks;
    Student(int sid,String sname,int smarks)
    {
        this.sid=sid;
        this.sname=sname;
        this.smarks=smarks;
    }
    void setName(String name) { this.sname = name; }
     void setMarks(int marks) { this.smarks = marks; }

    int getSid()
    {
        return sid;
    }
    String getSname()
    {
        return sname;
    }
    int getSmarks()
    {
        return smarks;
    }
    public String toString()
    {
        return sid+"           "+sname+"            "+smarks;
    }
}
class Main
{
    static Scanner sc=new Scanner(System.in);
    static List <Student>al=new ArrayList<>();
    static void addStudent()
    {
        System.out.println("Enter student id");
        int id=sc.nextInt();
        System.out.println("Enter student name");
        String sname=sc.next();
        System.out.println("enter student marks");
        int marks=sc.nextInt();
        al.add(new Student(id,sname,marks));
        System.out.println("Student added successfully");
    }
    static void updateStudent()
    {
        int c=0;
        System.out.println("enter student id");
        int id=sc.nextInt();
        for(Student s:al)
        {
            if(s.getSid()==id)
            {
                c++;
                System.out.println("enter student name");
                String sname=sc.next();
                System.out.println("enter student marks");
                s.setName(sname);
                int marks=sc.nextInt();
                s.setMarks(marks);
            }
        }
        if(c==0)
        {
            System.out.println("Student details not found");
        }
    }
    static void deleteStudent()
    {
        int c=0;
          System.out.println("Enter student id");
    int sid = sc.nextInt();
    boolean found = false;

    Iterator<Student> it = al.iterator();
    while (it.hasNext()) {
        Student s = it.next();
        if (s.getSid() == sid) {
            it.remove(); 
            c++;
            found = true;
            System.out.println("Student deleted successfully");
            break;
        }
    }

    if (!found) {
        System.out.println("Student details not found");
    }
    else
    {
        System.out.println("array list is empty");
    }
               
       
    }
    static void viewStudent()
    {
        if(!al.isEmpty())
        {
            System.out.println("StudentId StudentName  StudentMarks");
            System.out.println("---------------------------------------");
            for(Student x:al)
            {
                System.out.println(x);
            }
            System.out.println("---------------------------------------");
        }
        else
        System.out.println("no student details found");
    }
    public static void main(String[] args)
    {
        while(true)
        {
           
             System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int n=sc.nextInt();
            switch(n)
            {
                case 1:
                    addStudent();
                    break;
                case 2:
                     viewStudent();
                    
                    break;
                case 3:
                     updateStudent();
                   
                        break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    System.exit(0);
                    
                default:
                System.out.println("please enter valid option");
            }
        }
    }
}
