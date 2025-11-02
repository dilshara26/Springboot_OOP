public interface UserManagement {
    void login(String userName, String Password);

    void forgetPassword(String email);

    default void manageInfo(){
        System.out.println("Managing info from interface in User Management");
    }

}
