package davaleba2;

public class Admin_N1 extends User_N2 {
    public void deleteUser(String username){
        if (username != null && !username.isEmpty()) {
            System.out.println("User deleted: " + username);
        }
        else {
            System.out.println("Invalid username");
        }
    }
}
