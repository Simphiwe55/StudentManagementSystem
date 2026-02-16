package za.ac.cput;

public class GraduateStudent extends Student {

    private boolean researchAssistant;
    private double stipend;

    private GraduateStudent(GraduateBuilder builder) {
        super(builder);  // Call parent constructor
        this.researchAssistant = builder.researchAssistant;
        this.stipend = builder.stipend;
    }

   @Override
    public double calculateTuition() {
        double baseTuition = 10000.0; // Fixed tuition for graduate students
        if (researchAssistant) {
            baseTuition -= stipend * 0.3; // 30% of stipend reduces tuition
        }
        return Math.max(baseTuition, 0); // Ensure tuition doesn't go below 0
    }

    @Override
    public String getStudentType() {
        return "Graduate Student";
    }

    //  Implement displayStudentDetails()
    @Override
    public void displayStudentDetails() {
        super.displayStudentDetails();  // Call parent display method first
        System.out.println("Research Assistant: " + (researchAssistant ? "Yes" : "No"));
        if (researchAssistant && stipend > 0) {
            System.out.println("Stipend: R" + stipend);
        }
    }


    public static class GraduateBuilder extends StudentBuilder {
        private boolean researchAssistant;
        private double stipend;

        // Constructor with required parameters for Graduate
        public GraduateBuilder(String studentId, String name, boolean researchAssistant) {
            super(studentId, name);
            this.researchAssistant = researchAssistant;  // researchAssistant status is required
        }

        // Optional field methods
        public GraduateBuilder stipend(double stipend) {
            this.stipend = stipend;
            // If stipend is set, student is automatically a research assistant
            if (stipend > 0) {
                this.researchAssistant = true;
            }
            return this;
        }

        @Override
        public GraduateBuilder email(String email) {
            this.email = email;
            return this;
        }

        @Override
        public GraduateBuilder department(String department) {
            this.department = department;
            return this;
        }

        @Override
        public Student build() {
            return new GraduateStudent(this);
        }
    }
}