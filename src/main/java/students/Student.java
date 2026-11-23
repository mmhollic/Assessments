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
}
