package za.ac.cput;

public class UndergraduateStudent extends Student {


    private int creditHours;
    private double scholarshipAmount;

    private UndergraduateStudent(UndergraduateBuilder builder) {
        super(builder);
        this.creditHours = builder.creditHours;
        this.scholarshipAmount = builder.scholarshipAmount;
    }

    //  Implement abstract methods
    @Override
    public double calculateTuition() {
        double baseTuition = creditHours * 500.0; // R500 per credit hour
        return baseTuition - scholarshipAmount;
    }

    @Override
    public String getStudentType() {
        return "Undergraduate Student";
    }

    // Implement displayStudentDetails()
    @Override
    public void displayStudentDetails() {
        super.displayStudentDetails();
        System.out.println("Credit Hours: " + creditHours);
        System.out.println("Scholarship Amount: R" + scholarshipAmount);
    }


    public static class UndergraduateBuilder extends StudentBuilder {
        private int creditHours;
        private double scholarshipAmount;

        // Constructor with required parameters for Undergraduate
        public UndergraduateBuilder(String studentId, String name, int creditHours) {
            super(studentId, name);
            this.creditHours = creditHours;  // creditHours is required for Undergraduate
        }

        // Optional field methods
        public UndergraduateBuilder scholarshipAmount(double scholarshipAmount) {
            this.scholarshipAmount = scholarshipAmount;
            return this;
        }

        @Override
        public UndergraduateBuilder email(String email) {
            this.email = email;
            return this;
        }

        @Override
        public UndergraduateBuilder department(String department) {
            this.department = department;
            return this;
        }

        @Override
        public Student build() {
            return new UndergraduateStudent(this);
        }
    }
}