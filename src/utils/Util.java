package utils;

import javax.sql.rowset.spi.SyncResolver;
import java.util.Scanner;

public class Util {
    public static Scanner scannerNum =new Scanner(System.in);
    public static Scanner scannerStr =new Scanner(System.in);


    public static int currentUserId;


    public static int userId=10;

    public static int postId=5;




    public static String getStr(String text){
        System.out.print(text +": ");
        return  scannerStr.nextLine();
    }

    public static int getInt(String text){
        System.out.print(text +": ");
        return  scannerNum.nextInt();
    }
}
