package assessments;

public abstract class Assessment {
    private String name;
    private double weight;
    public Assessment(String name, double weight){
        this.name=name;
        this.weight = weight;
    }
    public String getName(){
        return name;
    }
    public double getWeight(){
        return weight;
    }
    public abstract double getAssessmentMark();

    public abstract boolean isAIPermitted();
    public abstract void printSubAssessmentMarks();

    public void printReport(){
        System.out.printf("  %s: %.2f%%%n", getName(), getAssessmentMark());
        printSubAssessmentMarks();
    }

}
