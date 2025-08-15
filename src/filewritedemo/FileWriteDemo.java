/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package filewritedemo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.Buffer;
import java.util.Scanner;

/**
 *
 * @author 344_09
 */
public class FileWriteDemo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        String filename;
        String friendName;
        int numFriends;
        
        Scanner scan = new Scanner(System.in);
        System.out.print("How many friend do you have :");
        numFriends=scan.nextInt();
        scan.nextLine();
        System.out.print("Enter the filename :");
        filename=scan.nextLine();
        FileWriter fwriter = new FileWriter(filename);
        PrintWriter outputFile = new PrintWriter(fwriter);
        
        for(int x = 1;x<=numFriends;x++){
            System.out.print("Enter your friend's name "+numFriends+" friend "+x+": ");
            friendName = scan.nextLine();
            outputFile.println(friendName);
        }
        outputFile.close();
        System.out.println("Date written to the file.");
        
        FileReader fread = new FileReader(filename);
        BufferedReader inputFile = new BufferedReader(fread);
        
        String str = inputFile.readLine();
        while(str !=null){
            System.out.println(str);
            str = inputFile.readLine();
        }
        inputFile.close();
    }
    
    
    
    
}
