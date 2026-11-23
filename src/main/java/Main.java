import assessments.AssessmentFeed;
import students.MScStudent;
import students.Student;
import students.UGStudent;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> cids = AssessmentFeed.getCIDs();
        ArrayList<Student> students = new ArrayList<>();
        for (String cid : cids) {
            if (AssessmentFeed.getStudentType(cid).equals("MSc"))
                students.add(new MScStudent(cid));
            else
                students.add(new UGStudent(cid));
        }
        for(Student student : students) {
            System.out.println(student.getName()+" "+student.getModuleMark());
        }
    }
}
