class Student
{
    public int rollNo;
    public String name;
    
    Student(int rollNo, String name)
    {
        this.name = name;
        this.rollNo = rollNo;
    }
}

class Main {
    public static void main(String[] args) {
        Student[] arr = new Student[2];
        // arr = new Student[2];
        
        arr[0] = new Student(1, "Ameya");
        arr[1] = new Student(2, "Anuj");
        
        System.out.println(arr[0].name);
        System.out.println(arr[1].name);
    }
}
