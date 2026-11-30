package davaleba2;

public class User_N1 {
    private String username;
    private String password;
    private int age;

    public void setUsername(String username) {
        this.username = username;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public void setAge(int curAge) {
        age = curAge;
    }

    public void validateUser() {
        if (username != null && username.length() > 0 && password != null && password.length() >= 8 && age >=18) {
            System.out.println("User validation passed");
            //'username.length() > 0' can be replaced with '!username.isEmpty()' - მიყვითლებს, მაგრამ მაინც 1-ლი ვარიანტი დავტოვე
        }
        else {
            System.out.println("User validation failed");
        }
    }
}

