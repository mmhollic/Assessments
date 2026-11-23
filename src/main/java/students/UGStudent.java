package students;

import assessments.AIProjectAssessment;
import assessments.ProgrammingAssessment;

public class UGStudent extends Student {

    public  UGStudent(String cid) {
        super(cid);
        assessments.add(new ProgrammingAssessment(cid, 30));
        assessments.add(new AIProjectAssessment(cid,70));
    }


}
