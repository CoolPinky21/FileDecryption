 /*
  Ashley Palmer
July 2025
Chapter 11
*/
import java.io.*;
public class FileDecryption {
   public static void main(String[] args) {
   //declare the variables
      int line;
      char ch;
      try {
      //make sure I can read and write to the files
         FileReader freader = new FileReader("encrypted.dat");
         FileWriter fwriter = new FileWriter("decrypted.dat");
      //read the first line of the file
         line = freader.read();
         //while there is still a line
         while (line != -1) {
         //convert ta line to character
            ch = (char) line;
            //remove all the *
            if (ch == '*') {
               line = freader.read();
            }
            //replace all the @(put the spaces back)
            if (ch == '@') {
               fwriter.write(' ');
            } else {
               fwriter.write(ch);
            }
            //move to next line
            line = freader.read();
         }
         //close the reader and writer
         freader.close();
         fwriter.close();
         //sees if there is a file error
      } catch (IOException e) {
         System.out.println("Error");
      }
   }
}
