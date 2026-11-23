package assessments;

public class AIProjectAssessment extends Assessment {
    private double functionalityMark;
    private double validationMark;

    public AIProjectAssessment(String cid, double weight) {
        super(AssessmentFeed.AI_PROJECT,weight);
        functionalityMark = AssessmentFeed.getResult(cid,AssessmentFeed.AI_PROJECT,AssessmentFeed.FUNCTIONALITY_MARK);
        validationMark = AssessmentFeed.getResult(cid,AssessmentFeed.AI_PROJECT,AssessmentFeed.VERIFICATION_MARK);
    }

    @Override
    public double getAssessmentMark() {
        return functionalityMark*0.4+validationMark*0.6;
    }
}
