public class Teacher extends Student {
    private String title;  // Chức danh

    public Teacher(String fullName, String id, String email, String title) {
        super(fullName, id, email);
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
