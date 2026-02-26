import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        int choice;

        do {
            System.out.println("===== QUAN LY SINH VIEN =====");
            System.out.println("1. Them");
            System.out.println("2. Hien thi");
            System.out.println("3. Tim theo ID");
            System.out.println("4. Xoa");
            System.out.println("5. Sap xep theo diem");
            System.out.println("6. Sap xep theo ten");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("ID: ");
                    String id = sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Age: ");
                    int age = Integer.parseInt(sc.nextLine());

                    System.out.print("Gender: ");
                    String gender = sc.nextLine();

                    System.out.print("Math: ");
                    double math = Double.parseDouble(sc.nextLine());

                    System.out.print("Physics: ");
                    double physics = Double.parseDouble(sc.nextLine());

                    System.out.print("Chemistry: ");
                    double chemistry = Double.parseDouble(sc.nextLine());

                    Student s = new Student(id, name, age, gender,
                            math, physics, chemistry);

                    if (manager.addStudent(s))
                        System.out.println("Them thanh cong.");
                    else
                        System.out.println("Them that bai.");

                    break;

                case 2:
                    manager.displayAll();
                    break;

                case 3:
                    System.out.print("Nhap ID: ");
                    Student found = manager.findById(sc.nextLine());
                    if (found != null)
                        found.display();
                    else
                        System.out.println("Khong tim thay.");
                    break;

                case 4:
                    System.out.print("Nhap ID can xoa: ");
                    if (manager.delete(sc.nextLine()))
                        System.out.println("Xoa thanh cong.");
                    else
                        System.out.println("Khong tim thay.");
                    break;

                case 5:
                    manager.sortByAverageDesc();
                    System.out.println("Da sap xep theo diem.");
                    break;

                case 6:
                    manager.sortByNameAZ();
                    System.out.println("Da sap xep theo ten.");
                    break;
            }

        } while (choice != 0);

        sc.close();
    }
}