public class Report {
    public void executeGradeReport(double score){
        if(!validateScore(score)){
            System.out.println("Invalid score!");
            return;
        }
        char grade = calculateLetterGrade(score);
        displayPerformanceMessage(grade);
    }
}

