package za.ac.cput;

public class Main {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("STUDENT MANAGEMENT SYSTEM");
        System.out.println("==========================================\n");

        // 1.  Create objects for UndergraduateStudent and GraduateStudent
        // 2.  using the Builder pattern to construct each

        System.out.println("--- Creating UndergraduateStudent using Builder Pattern ---");
        // Create UndergraduateStudent object using its Builder
        UndergraduateStudent undergrad = (UndergraduateStudent)
                new UndergraduateStudent.UndergraduateBuilder("ST2024001", "Simphiwe Nkosi", 25)
                        .email(" nkosisimphiwen@cput.ac.za")
                        .department("Information Technology")
                        .scholarshipAmount(2000.0)
                        .build();

        System.out.println("\n--- Creating GraduateStudent using Builder Pattern ---");
        // Create GraduateStudent object using its Builder
        GraduateStudent grad = (GraduateStudent)
                new GraduateStudent.GraduateBuilder("GR2024001", "David Smith", true)
                        .email("david.smith@university.ac.za")
                        .department("Information Systems")
                        .stipend(15000.0)
                        .build();

        //  Display the students' details
        System.out.println("\n\n==========================================");
        System.out.println("STUDENT DETAILS");
        System.out.println("==========================================\n");

        System.out.println("UNDERGRADUATE STUDENT:");
        System.out.println("----------------------");
        undergrad.displayStudentDetails();

        System.out.println("\nGRADUATE STUDENT:");
        System.out.println("----------------------");
        grad.displayStudentDetails();

        //  Demonstrate polymorphism
        System.out.println("\n\n==========================================");
        System.out.println("POLYMORPHISM DEMONSTRATION");
        System.out.println("==========================================\n");

        Student[] students = {undergrad, grad};
        for (Student student : students) {
            System.out.println("Student Type: " + student.getStudentType());
            System.out.println("Calculated Tuition: R" + String.format("%.2f", student.calculateTuition()));
            System.out.println("---");
        }
    }
}