package org.example;

import java.sql.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public static void main(String[] args)
    {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");//Driver class load
        } catch (ClassNotFoundException ex)
        {
            throw new RuntimeException(ex);
        }
        try
        {
            Connection connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root", "ranjit6371");//create connection

            CallableStatement cl=connection.prepareCall("{call StudentName(?,?)}");//1//set parameter//2

            cl.setInt(1,101);//3//IF YOU WANT GET THE DATA FROM DATABASE//types is a abstract class which is conatin all the datatype as in constant
            cl.execute();//4
            cl.registerOutParameter(2, Types.VARCHAR);
            String sname = cl.getString(2);//5//recollecting the data from database
            System.out.println("student name is" + sname);

        }
        catch (SQLException el)
          {
              System.out.println(el);
          }
    }
}