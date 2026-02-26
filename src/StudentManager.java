public class StudentManager {

    private Student[] students = new Student[100];
    private int count = 0;

    // ===== Thêm sinh viên =====
    public boolean addStudent(Student s) {

        if (count >= students.length)
            return false;

        // kiểm tra trùng mã
        for (int i = 0; i < count; i++) {
            if (students[i].getId().equalsIgnoreCase(s.getId()))
                return false;
        }

        students[count++] = s;
        return true;
    }

    // ===== Hiển thị =====
    public void displayAll() {

        if (count == 0) {
            System.out.println("Danh sach rong.");
            return;
        }

        System.out.printf("%-10s %-20s %-5s %-8s %-6s %-10s\n",
                "ID", "Name", "Age", "Gender", "Avg", "Rank");

        for (int i = 0; i < count; i++) {
            students[i].display();
        }
    }

    // ===== Tìm theo mã =====
    public Student findById(String id) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId().equalsIgnoreCase(id))
                return students[i];
        }
        return null;
    }

    // ===== Xóa sinh viên =====
    public boolean delete(String id) {

        for (int i = 0; i < count; i++) {
            if (students[i].getId().equalsIgnoreCase(id)) {

                // dịch mảng
                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }

                students[--count] = null;
                return true;
            }
        }
        return false;
    }

    // ===== Bubble Sort theo điểm giảm dần =====
    public void sortByAverageDesc() {

        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {

                if (students[j].getAverage() < students[j + 1].getAverage()) {

                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }
    }
    // ===== Selection Sort theo tên A-Z =====
    public void sortByNameAZ() {

        for (int i = 0; i < count - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < count; j++) {
                if (students[j].getName()
                        .compareToIgnoreCase(students[minIndex].getName()) < 0) {
                    minIndex = j;
                }
            }

            Student temp = students[i];
            students[i] = students[minIndex];
            students[minIndex] = temp;
        }
    }
}