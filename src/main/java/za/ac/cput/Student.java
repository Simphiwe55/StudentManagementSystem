package za.ac.cput;


public abstract class Student {
    protected String studentId;
    protected String name;
    protected String email;
    protected String department;

    protected Student(StudentBuilder builder) {
        this.studentId = builder.studentId;
        this.name = builder.name;
        this.email = builder.email;
        this.department = builder.department;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", department='" + department + '\'' +
                '}';
    }

    public abstract double calculateTuition();
    public abstract String getStudentType();

    public void displayStudentDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Department: " + department);
        System.out.println("Student Type: " + getStudentType());
        System.out.println("Tuition: R" + String.format("%.2f", calculateTuition()));
}

    public abstract static class StudentBuilder{
        protected String studentId;
        protected String name;

        protected String email;
        protected String department;


       //required Parameters
        public StudentBuilder (String studentId, String name){ // required parameters are inside the  Builder
            this.studentId = studentId;
            this.name = name;
        }

        public StudentBuilder email (String email){ // Optional are declared as methods which returns builder
            this.email = email;
            return this;
        }
        public StudentBuilder department (String department) {
            this.department = department;
            return this;

        }

        public abstract Student build();

    }
}