package Classes;

public class Student {
    private int id;
    private String name;
    private String program;
    private double cgpa;

    public Student(int id, String name, String program, double cgpa) {
        this.id = id;
        this.name = name;
        this.program = program;
        this.cgpa = cgpa;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getProgram() { return program; }
    public double getCgpa() { return cgpa; }

    public void setName(String name) { this.name = name; }
    public void setProgram(String program) { this.program = program; }
    public void setCgpa(double cgpa) { this.cgpa = cgpa; }
}
