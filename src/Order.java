public interface Order {

    int hello = 90;

    void setAccessToInventory(String email, String ManagerId);
    void resetAccessToInventory(String email,String ManagerId, String Reason );
    void forgetPassword(String email);

    default void manageInfo(){
        System.out.println("Managing info from interface from Order");
    }
}
