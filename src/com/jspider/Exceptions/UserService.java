package com.jspider.Exceptions;

import java.util.Scanner;

public class UserService
{
    public void login(String userName,String password) throws IllegalArgumentException
    {
        String un = "user1";
        String pw = "abc@123";
        if(userName.equals(un) && password.equals(pw))
        {
            System.out.println("Login sucusfully");
        }
        else
        {
            System.out.println("Login falied");
            IllegalArgumentException e = new IllegalArgumentException("Invalid username/password");
            throw e;
        }
    }
    public void showHomePage()
    {
        System.out.println("This is Home-Page");
    }
    public static void main(String[] args) {
        System.out.println("Program starts..");
        Scanner sc = new Scanner(System.in);
        UserService us = new UserService();
        System.out.println("Enter username : ");
        String userName = sc.next();
        System.out.println("Enter password");
        String password = sc.next();
        us.login(userName,password);
        us.showHomePage();

        System.out.println("Program ends..");

    }
}
