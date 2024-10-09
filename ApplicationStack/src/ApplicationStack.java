import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import javax.swing.JFileChooser;

public class ApplicationStack 
{

	public static void main(String[] args) 
	{
		ApplicationStack main = new ApplicationStack();
		main.go();

	}
	public void go()
	{
		StackImplementation<Character> stack = new StackImplementation<Character>();
		JFileChooser chooser = new JFileChooser();
		
	    int returnVal = chooser.showOpenDialog(null);
	    
	    if(returnVal == JFileChooser.APPROVE_OPTION) 
	    {
	    	File file = chooser.getSelectedFile();
	    	Scanner input = null;
	    	
	    	try
	    	{
	    		input = new Scanner(file);
	    	} catch (FileNotFoundException e)
	    	{
	    		System.out.println("Could not find the file " + file.getName());
	    		return;
	    	}
	    	
	    	while (input.hasNextLine())
	    	{
	    		String val = input.nextLine();
	    		for (int i = 0; i < val.length(); i++)
	    		{
	    			char checkOpen = ' ';
	    			char checkClose = ' ';
	    			char chara = val.charAt(i);
	    			if (chara == '[' || chara == '{' || chara == '(')
	    			{
	    				checkOpen = chara;
	    				stack.push(chara);
	    			}
	    			if (chara == ']' || chara == '}' || chara == ')')
	    			{
	    				if (stack.isEmpty() == true)
	    				{
	    					System.out.println("Stack is empty with a close braket. Error on line " + i);
	    					break;
	    				}
	    				else
	    				{
	    					checkClose = chara;
	    					stack.pop();
	    	    			if(checkIfValid(checkOpen, checkClose))
	    	    			{
	    	    				
	    	    			}
	    	    			else
	    	    			{
	    	    				System.out.println("Not the correct the close bracket on the end bracket");
	    	    			}

	    				}
	    			}
	    		}
	    	}
	    	if (!(stack.isEmpty()))
	    	{
	    		System.out.println("No close bracket");
	    	}
	    }
	}
	public boolean checkIfValid(char open, char close)
	{
		if (open == '[' && close != ']')
		{
			return false;
		}
		if (open == '{' && close != '}')
		{
			return false;
		}
		if (open == '(' && close != ')')
		{
			return false;
		}
		return true;
	}

}
