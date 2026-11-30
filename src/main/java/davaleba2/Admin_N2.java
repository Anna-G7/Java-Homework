package davaleba2;

public class Admin_N2 extends User_N3 implements Access{
    @Override
    void displayRole() {
        System.out.println("Role: Admin");
        }

    @Override
    public void checkAccess() {
        System.out.println("Access granted");
    }
}
