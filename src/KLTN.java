public class KLTN<T extends Student, V extends Student> {
    private T student;
    private V advisorOrTeacher;
    private String thesisName;

    public KLTN(T student, V advisorOrTeacher, String thesisName) {
        this.student = student;
        this.advisorOrTeacher = advisorOrTeacher;
        this.thesisName = thesisName;
    }

    public String getThesisName() {
        return thesisName;
    }

    public T getStudent() {
        return student;
    }

    public V getAdvisorOrTeacher() {
        return advisorOrTeacher;
    }

    @Override
    public String toString() {
        return "KLTN{" +
                "Thesis Name='" + thesisName + '\'' +
                ", Student='" + student.getFullName() + '\'' +
                ", Advisor/Teacher='" + advisorOrTeacher.getFullName() + '\'' +
                '}';
    }
}
