/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package employeefile;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 *
 * @author Mpho M
 */
public class EmployeeFile {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        File fileReadFrom = new File("employees.txt");
        File fileWriteTo = new File("highsalaries.txt");
        
        int empCount = 0;
        int amount = 5000;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(fileReadFrom))) 
        {
            String line;
            
            while((line = reader.readLine()) != null)
            {
                String[] parts = line.split(",");
                
                if(parts.length == 2)
                {
                   int sal = Integer.parseInt(parts[1].trim());
                   //count amount get more than 5000
                   if(sal > amount)
                   {
                       empCount++;
                   }
                }
            }
            reader.close();
            PrintWriter pw = new PrintWriter(new FileWriter(fileWriteTo));
            pw.println("Number of employees earning above 5000 is: " + empCount);
            
            pw.close();
        } catch (IOException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
