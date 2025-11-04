public class Main {
    public static void main(String[] args) {
        // Tạo các sinh viên và giảng viên
        Student student1 = new Student("To Hong Khanh", "22022120", "22022120@vnu.edu.vn");
        Student student2 = new Student("Nguyen Van A", "22022121", "22022121@vnu.edu.vn");

        Teacher teacher1 = new Teacher("PhD. B", "789", "b@vun.edu.vn", "PhD");
        Advisor advisor1 = new Advisor("Nguyen Van C", "c@vnu.edu.vn");

        // Tạo các khóa luận tốt nghiệp
        KLTN<Student, Teacher> klt1 = new KLTN<>(student1, teacher1, "Thesis on AI");
        KLTN<Student, Advisor> klt2 = new KLTN<>(student2, advisor1, "Thesis on Blockchain");

        // Tạo danh sách các khóa luận và in ra sau khi sắp xếp
        ListSortable<KLTN<?, ?>> thesisList = new ListSortable<>();
        thesisList.addItem(klt1);
        thesisList.addItem(klt2);

        // In danh sách các khóa luận sau khi sắp xếp theo tên
        thesisList.print();
    }
}
