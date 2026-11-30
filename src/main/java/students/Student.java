package students;

import assessments.Assessment;
import assessments.AssessmentFeed;

import java.util.ArrayList;

public class Student {
    private String name;
    private String cid;

    protected ArrayList<Assessment> assessments=new ArrayList<>();

    public Student(String cid) {
        this.name = AssessmentFeed.getStudentName(cid);
        this.cid = cid;
    }

    public double getModuleMark(){
        double mark = 0;
        for(Assessment assessment : assessments){
            mark += assessment.getAssessmentMark()*assessment.getWeight();
        }
        return mark/100;
    }

    public String getName() {
        return name;
    }

    public String getCid(){
        return cid;
    }

    public String getType(){
        return AssessmentFeed.getStudentType(cid);
    }

    public String getAssessmentResult(String name){
        for(Assessment assessment : assessments){
            if(assessment.getName().equals(name))
                return String.format("%.2f%%", assessment.getAssessmentMark());
        }
        return "N/A";
    }

    public double getAverageMark(boolean aiPermitted){
        double total = 0;
        int count = 0;
        for(Assessment assessment : assessments){
            if(assessment.isAIPermitted() == aiPermitted){
                total += assessment.getAssessmentMark();
                count++;
            }
        }
        return count == 0 ? Double.NaN : total/count;
    }

    public boolean hasAIDiscrepancy(){
        return getAverageMark(true) - getAverageMark(false) >= 20;
    }

    public void printReport(){
        System.out.println(getName()+" ("+getCid()+", "+getType()+")");
        for(Assessment assessment : assessments){
            assessment.printReport();
        }
        System.out.printf("  Module mark: %.2f%%%n", getModuleMark());
        System.out.printf("  AI-permitted average: %.2f%%%n", getAverageMark(true));
        System.out.printf("  Non-AI average: %.2f%%%n", getAverageMark(false));
        System.out.println("  AI discrepancy: "+(hasAIDiscrepancy()?"Yes":"No"));
        System.out.println();
    }

}
