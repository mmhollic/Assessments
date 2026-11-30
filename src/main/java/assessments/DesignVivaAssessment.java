package assessments;

public class DesignVivaAssessment extends Assessment {
    private double design;
    private double explanation;
    public DesignVivaAssessment(String cid,double weight){
        super(AssessmentFeed.DESIGN_VIVA, weight);
        explanation = AssessmentFeed.getResult(cid, AssessmentFeed.DESIGN_VIVA,AssessmentFeed.EXPLANATION_MARK);
        design = AssessmentFeed.getResult(cid,  AssessmentFeed.DESIGN_VIVA,AssessmentFeed.DESIGN_MARK);
    }
    @Override
    public double getAssessmentMark() {
        return (design+explanation)/2;
    }

    @Override
    public boolean isAIPermitted(){
        return false;
    }

    @Override
    public void printSubAssessmentMarks(){
        System.out.printf("    %s: %.2f%%%n", AssessmentFeed.DESIGN_MARK, design);
        System.out.printf("    %s: %.2f%%%n", AssessmentFeed.EXPLANATION_MARK, explanation);
    }

}
