public class OrderHandlingUserManagement implements UserManagement,Order {


    @Override
    public void login(String userName, String Password) {
        System.out.println("Login from Order Side");
    }

    @Override
    public void forgetPassword(String email) {
        System.out.println("Set Password from Order Side");

    }

    @Override
    public void manageInfo() {
        //write your own logic

        //to use an existing default function
        UserManagement.super.manageInfo();
    }

    @Override
    public void setAccessToInventory(String email, String ManagerId) {

    }

    @Override
    public void resetAccessToInventory(String email, String ManagerId, String Reason) {

    }


}
