import java.util.ArrayList;
import java.util.List;

public class ExamResultAnalyzer {
    private final ArrayList<Student> students = new ArrayList<>();

    public boolean addStudent(Student student) {
        if (findByRollNumber(student.getRollNumber()) != null) return false;
        students.add(student);
        return true;
    }

    // Linear Search
    public Student findByRollNumber(int roll) {
        for (Student s : students) if (s.getRollNumber() == roll) return s;
        return null;
    }

    public boolean deleteStudent(int roll) {
        Student s = findByRollNumber(roll);
        return s != null && students.remove(s);
    }

    public List<Student> getStudents() { return new ArrayList<>(students); }

    // Bubble Sort: descending marks; sorts a copy, not the original list.
    public List<Student> getRankList() {
        ArrayList<Student> sorted = new ArrayList<>(students);
        for (int i = 0; i < sorted.size() - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < sorted.size() - i - 1; j++) {
                if (sorted.get(j).getMarks() < sorted.get(j + 1).getMarks()) {
                    Student temp = sorted.get(j);
                    sorted.set(j, sorted.get(j + 1));
                    sorted.set(j + 1, temp);
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
        return sorted;
    }

    public int count() { return students.size(); }
    public double average() {
        if (students.isEmpty()) return 0;
        double total = 0;
        for (Student s : students) total += s.getMarks();
        return total / students.size();
    }
    public Student highest() {
        if (students.isEmpty()) return null;
        Student best = students.get(0);
        for (Student s : students) if (s.getMarks() > best.getMarks()) best = s;
        return best;
    }
    public Student lowest() {
        if (students.isEmpty()) return null;
        Student worst = students.get(0);
        for (Student s : students) if (s.getMarks() < worst.getMarks()) worst = s;
        return worst;
    }
}
