public class Admin extends User {

    public Admin(String username) {
        super(username, "ADMIN");
    }

    public void showAdminMenu() {
        System.out.println("\n--- Admin Menu ---");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Exit");
    }
}
