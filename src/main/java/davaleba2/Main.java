package davaleba2;

public class Main {
    public static void main(String[] args) {

        System.out.println("--- Task 1: ---");

        System.out.println("-1st user-");
        User_N1 user1 = new User_N1();
        user1.setUsername("Anu");
        user1.setPassword("1234567");
        user1.setAge(7);
        user1.validateUser();

        System.out.println();

        System.out.println("-2nd user-");
        User_N1 user2 = new User_N1();
        user2.setUsername("Annu");
        user2.setPassword("12345678");
        user2.setAge(27);
        user2.validateUser();


        System.out.println("\n");
        System.out.println("--- Task 2: ---");

        Admin_N1 admin = new Admin_N1();
        admin.username = "Gugu";
        admin.email = "GG@gmail.com";

        admin.displayUserInfo();
        admin.deleteUser("GG");
        admin.deleteUser("");


        System.out.println("\n");
        System.out.println("--- Task 3: ---");

        Admin_N2 admin2 = new Admin_N2();
        admin2.username = "AnGu";
        System.out.println(admin2.username);
        admin2.checkAccess();
        admin2.displayRole();
    }
}

