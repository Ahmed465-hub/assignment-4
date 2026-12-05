public class Student {
    private final int id;
    private String name; 
    private double mathGrade,scienceGrade;

    private static int studentCount;
     
    public int getId() {
        return id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setMathGrade(double mathGrade) {
    
        this.mathGrade = mathGrade;
}
    public double getMathGrade() {
        return mathGrade;
    }
    public void setScienceGrade(double scienceGrade) {
         
        this.scienceGrade = scienceGrade;
    
    }
    public double getScienceGrade() {
        return scienceGrade;

    }
    public static int getStudentCount() {
        return studentCount;
    }
    
    public Student(int id, String name) {
        this(id, name, 0.0, 0.0);
    }
    public Student(int id, String name, double mathGrade, double scienceGrade) {
        this.id = id;
        this.name = name;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);
        studentCount++;
    }
    public double getAverage(){
        return getMathGrade() + getScienceGrade() / 2;
    }
    public void displayInfo() {
        System.out.println("Student ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Math Grade: " + getMathGrade());
        System.out.println("Science Grade: " + getScienceGrade());
        System.out.println("Average Grade: " + getAverage());
        if (getAverage() >= 60) {
            System.out.println("Status: Passed");
        } else {
            System.out.println("Status: Failed");
        }
    }
}
