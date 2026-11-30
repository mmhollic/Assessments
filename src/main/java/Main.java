import assessments.AssessmentFeed;
import students.MScStudent;
import students.Student;
import students.UGStudent;

import javax.swing.*;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.GraphicsEnvironment;
import java.awt.Dimension;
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
            student.printReport();
        }
        showResults(students);
    }

    private static void showResults(List<Student> students){
        JFrame frame = new JFrame("Assessment Results");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String[] headings = {"Student name", "CID", "Type",
                AssessmentFeed.PROGRAMMING_TEST, AssessmentFeed.AI_PROJECT,
                AssessmentFeed.DESIGN_VIVA, "Module mark"};
        JPanel grid = new JPanel(new GridLayout(students.size()+1, headings.length, 1, 1));
        grid.setBackground(Color.LIGHT_GRAY);
        for(String heading : headings){
            addCell(grid, heading, new Color(225,225,225));
        }
        for(Student student : students){
            Color colour = student.hasAIDiscrepancy() ? Color.RED : Color.WHITE;
            addCell(grid, student.getName(), colour);
            addCell(grid, student.getCid(), colour);
            addCell(grid, student.getType(), colour);
            addCell(grid, student.getAssessmentResult(AssessmentFeed.PROGRAMMING_TEST), colour);
            addCell(grid, student.getAssessmentResult(AssessmentFeed.AI_PROJECT), colour);
            addCell(grid, student.getAssessmentResult(AssessmentFeed.DESIGN_VIVA), colour);
            addCell(grid, String.format("%.2f%%", student.getModuleMark()), colour);
        }
        frame.add(new JScrollPane(grid));
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void addCell(JPanel grid, String text, Color colour){
        JLabel label = new JLabel("<html><center>"+text+"</center></html>", SwingConstants.CENTER);
        label.setOpaque(true);
        label.setBackground(colour);
        label.setForeground(Color.BLACK);
        label.setBorder(BorderFactory.createEmptyBorder(8, 5, 8, 5));
        label.setPreferredSize(new Dimension(150, 55));
        grid.add(label);
    }
}
