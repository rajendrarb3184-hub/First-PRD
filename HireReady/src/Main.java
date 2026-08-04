
public class Main {

    public static void main(String[] args) {

        System.out.println("================================================");
        System.out.println("        CAMPUS PLACEMENT APPLICATION REPORT");
        System.out.println("================================================");
        // Student Profile

        String candidateName = "Aarav";
        int registrationNumber = 24031;
        String degree = "B.E. Computer Science";
        int graduationYear = 2026;
        double degreePercentage = 72.5;
        int activeBacklogs = 0;

        int aptitudeCorrectAnswers = 38;
        int aptitudeTotalQuestions = 50;

        int codingTestCasesPassed = 8;
        int codingTotalTestCases = 10;

        int communicationScore = 68;

        boolean projectCompleted = true;
        boolean profileVerified = true;

        System.out.println("Candidate Name: " + candidateName);
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Degree: " + degree);
        System.out.println("Graduation Year: " + graduationYear);
        System.out.println("Degree Percentage: " + degreePercentage);
        System.out.println("Active Backlogs: " + activeBacklogs);

        System.out.println("Aptitude Score: " + aptitudeCorrectAnswers + "/" + aptitudeTotalQuestions);
        System.out.println("Coding Score: " + codingTestCasesPassed + "/" + codingTotalTestCases);
        System.out.println("Communication Score: " + communicationScore);

        System.out.println("Project Completed: " + projectCompleted);
        System.out.println("Profile Verified: " + profileVerified);

        System.err.println("------------------------------------------------------");
        // Calculate Percentages

        double aptitudePercentage = (double) aptitudeCorrectAnswers / aptitudeTotalQuestions * 100;
        double codingPercentage = (double) codingTestCasesPassed / codingTotalTestCases * 100;

        // Display Output
        System.out.println("Aptitude Score          : " + aptitudeCorrectAnswers + " / " + aptitudeTotalQuestions);
        System.out.println("Aptitude Percentage     : " + aptitudePercentage);
        System.out.println("Coding Test Cases       : " + codingTestCasesPassed + " / " + codingTotalTestCases);
        System.out.println("Coding Percentage       : " + codingPercentage);
        System.out.println("Communication Score     : " + communicationScore);
        System.out.println("Project Completed       : " + (projectCompleted ? "Yes" : "No"));
        System.out.println("Profile Verified        : " + (profileVerified ? "Yes" : "No"));// Eligibility Conditions

        System.err.println("-------------------------------------------------------");

        boolean degreeEligible = degreePercentage >= 60;
        boolean backlogEligible = activeBacklogs == 0;
        boolean graduationEligible = graduationYear == 2026;
        boolean aptitudeEligible = aptitudePercentage >= 70;
        boolean codingEligible = codingPercentage >= 80;
        boolean communicationEligible = communicationScore >= 60;

        // Display Eligibility
        System.out.println("Degree Eligibility      : " + (degreeEligible ? "Eligible" : "Not Eligible"));
        System.out.println("Backlog Eligibility     : " + (backlogEligible ? "Eligible" : "Not Eligible"));
        System.out.println("Graduation Year         : " + (graduationEligible ? "Eligible" : "Not Eligible"));
        System.out.println("Aptitude Eligibility    : " + (aptitudeEligible ? "Eligible" : "Not Eligible"));
        System.out.println("Coding Eligibility      : " + (codingEligible ? "Eligible" : "Not Eligible"));
        System.out.println("Communication Status    : " + (communicationEligible ? "Eligible" : "Not Eligible"));

        System.err.println("-----------------------------------------------------");

        // Final Application Eligibility
        boolean applicationEligible = degreeEligible
                && backlogEligible
                && graduationEligible
                && aptitudeEligible
                && codingEligible
                && communicationEligible
                && projectCompleted
                && profileVerified;

        // Display Final Result
        System.out.println("Application Status      : "
                + (applicationEligible ? "Eligible to Apply" : "Not Eligible"));

        System.out.println("Next Action             : "
                + (applicationEligible ? "Submit the company application"
                        : "Improve eligibility and apply later"));

        System.err.println("========================================================");

    }
}
