package students;

import assessments.AIProjectAssessment;
import assessments.DesignVivaAssessment;
import assessments.ProgrammingAssessment;

public class MScStudent extends Student{


    public MScStudent(String cid){
        super(cid);
        assessments.add(new ProgrammingAssessment(cid,25));
        assessments.add(new AIProjectAssessment(cid,45));
        assessments.add(new DesignVivaAssessment(cid,30));

    }

}
