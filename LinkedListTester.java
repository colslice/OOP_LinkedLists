package assignment3;

// Name: Colin Hopkins
// Class: COP 3330 - Section 2
// Assignment: Programming Assignment 3
// Date:  July 27, 2024

// Description: This program reads input from a text file, stores positive integers in a linked list, and then performs a shrink
//              operation on the linked list. Then, the output is written to a different text file.


// Instructions: Before running the program, make sure you have the complete contents of the package. The package
//               should contain LinkedList.java and Node.java in addition to this LinkedListTester.java file.
//               Additionally, you must have a file called "data.txt" in the same directory as these files.
//               The text file can contain any positive or negative integers separated by a space.

//               If running from a command line, type "javac assignment3/LinkedListTester.java" while in the same directory as the package.
//               Then, type "java assignment3.LinkedListTester" to run. No user input is needed.

import java.io.*;
import java.util.*;

public class LinkedListTester {

    public static void main(String[] args){

        LinkedList list = new LinkedList();

        // Take in input from a file, use the shrink method from the assignment3.LinkedList class, and write the output into a text file.
        tokenizerFile("data.txt", list);
        list.shrink();
        writeFile("processed.txt", list);

    } // end of main


    /**
     *
     * This method is for taking in input from a text file and storing the positive integers in a linked list.
     *
     */
    public static void tokenizerFile(String fileName, LinkedList list){

        BufferedReader br;

        try{
            br = new BufferedReader(new FileReader(fileName));
            String fileString = br.readLine();
            StringTokenizer st = new StringTokenizer(fileString, " ");
            while (st.hasMoreTokens()){
                int token = Integer.parseInt(st.nextToken());
                if (token > 0){
                    list.addTail(token);
                }
            } // end of while
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    /**
     *
     * This method is for writing the contents of a linked list to a text file.
     */
    public static void writeFile(String fileName, LinkedList list){
        BufferedWriter bw;
        try{
            bw = new BufferedWriter(new FileWriter(fileName));
            String fileString = list.toString();
            bw.write(fileString);
            bw.close();
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
