package assessments;

public class ProgrammingAssessment extends Assessment {
    private double programMark;
    private double explainedSuccessfully;

    public ProgrammingAssessment(String cid,double weight){
        super(AssessmentFeed.PROGRAMMING_TEST,weight);
        programMark = AssessmentFeed.getResult(cid,AssessmentFeed.PROGRAMMING_TEST,AssessmentFeed.PROGRAM_MARK);
        explainedSuccessfully = AssessmentFeed.getResult(cid,AssessmentFeed.PROGRAMMING_TEST,AssessmentFeed.EXPLAINED_SUCCESSFULLY);
    }

    @Override
    public double getAssessmentMark() {
        return (explainedSuccessfully==1.0)?programMark:Math.min(programMark,40);
    }


    @Override
    public boolean isAIPermitted(){
        return false;
    }

    @Override
    public void printSubAssessmentMarks(){
        System.out.printf("    %s: %.2f%%%n", AssessmentFeed.PROGRAM_MARK, programMark);
        System.out.printf("    %s: %s%n", AssessmentFeed.EXPLAINED_SUCCESSFULLY, explainedSuccessfully == 1.0 ? "Yes (1)" : "No (0)");
    }

}
