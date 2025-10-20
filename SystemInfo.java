import java.io.*;
import java.util.*;

public class SystemInfo {
public static void main(String [] args ){
    System.out.println("=== Java System Info Report ===");
    System.out.println("OS: " + System.getProperty("os.name"));
    System.out.println("User:" + System.getProperty("user.name"));
    System.out.println("Java Version:" + System.getProperty("java.version"));
    System.out.println("JAVA_HOME:" + System.getenv("JAVA_HOME"));  
    System.out.println();
// read the system_report.txt from shell export
 try (Scanner sc = new Scanner(new File("system_report.txt"))){
 while (sc.hasNextLine()) {
      System.out.println(sc.nextLine());
  }
} catch (IOException e) {
 System.out.println("system_report.txt not found , please excute the shell script first!");
}
}
}
 
