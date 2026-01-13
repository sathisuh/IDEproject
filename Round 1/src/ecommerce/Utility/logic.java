package ecommerce.Utility;

import ecommerce.DTO.LoginInfo;
import ecommerce.DTO.User;

import java.util.List;
import java.util.Scanner;

public class logic {
    Scanner scanner=new Scanner(System.in);
    public User register()
    {
        System.out.println("enter username");
        String username= scanner.nextLine();
        System.out.println("enter email");
         String email= scanner.nextLine();
        System.out.println("enter password");
         String password= scanner.nextLine();
        User user=new User(username,email,password);

         return user;

    }
    public LoginInfo login()
    {
        System.out.println("enter username");
        String username= scanner.nextLine();

        System.out.println("enter password");
        String password= scanner.nextLine();
        LoginInfo loginInfo=new LoginInfo(username,password);

        return loginInfo;
    }

    public boolean validate(LoginInfo loginInfo, List<User> userList)
    {

        displayUser(userList);

        for (User user:userList)
        {
            if(user.getUsername().equals(loginInfo.getUsername())&&user.getPassword().equals(loginInfo.getPassword())) {
                return true;
            }
        }
        return false;

    }
    public void displayUser(List<User> userList)
    {
        System.out.println("user list");
        for(User user:userList)
            System.out.println(user.toString());
    }


}
