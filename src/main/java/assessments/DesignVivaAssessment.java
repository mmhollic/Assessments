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
}
