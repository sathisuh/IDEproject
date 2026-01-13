package ecommerce.Main;

import ecommerce.DTO.LoginInfo;
import ecommerce.DTO.User;
import ecommerce.Utility.logic;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("welcome to the application");
        Scanner scanner=new Scanner(System.in);
        List<User> userList=new ArrayList<>();
        logic l=new logic();

        while(true)
        {
            System.out.println("1. register 2.login 3.exit");
            l.displayUser(userList);
            int choice=scanner.nextInt();

            switch (choice)
            {
                case 1:
                    User user=l.register();
                    userList.add(user);
                    break;
                case  2:
                    LoginInfo loginInfo=l.login();
                    if(l.validate(loginInfo,userList))
                        System.out.println("login sucess");
                    else
                        System.out.println("failure");

                    break;
                case 3:
                    System.exit(1);

                default:
                    System.out.println("wrong optiosn");
            }

        }
    }
}
