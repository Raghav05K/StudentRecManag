package StudentRecManag;

import java.util.Scanner;

import crud.Operation;

/**
 * Hello world!
 *
 */
public class App 
{
	 public static void main( String[] args )
	    {
	    	Operation o=new Operation();
	        Scanner sc=new Scanner(System.in);
	        
	        System.out.println("Enter 1 to Create Student Data");
	        System.out.println("Enter 2 to View All Student Data");
	        System.out.println("Enter 3 to Update marks by student id");
	        System.out.println("Enter 4 to Delete a Student");
	        int i=sc.nextInt();
	        
	        switch (i) {
			case 1:{
				o.createStd();
				break;
			}
				
			case 2:{
				o.getAllData();
				break;
				
			}
			
			case 3:{
				o.updateData();
				break;
			}
			
			case 4:{
				o.deleteData();
				break;
			}
		
	        
	        }
	      
	        
	    }
}
