import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

import javax.swing.JFileChooser;

public class saveGame 
{
	File file;
	File fileOut;
	statesModel model;
	public saveGame(statesModel model)
	{
		this.model = model;
	}
	
	public void loadGame()
	{
		openFile();
	    Scanner input = null;
		try 
		{
			input = new Scanner(file);
		} 
		catch (FileNotFoundException e) 
		{
			// TODO Auto-generated catch block
			System.out.println("System could not the file.");
			return;
		}
		if(input.nextLine().equals("true"))
		{
			model.foundCowel();
		}
		if(input.nextLine().equals("true"))
		{
			model.foundChest();
		}
		if(input.nextLine().equals("true"))
		{
			model.foundPants();
		}
		if(input.nextLine().equals("true"))
		{
			model.foundBatarang();
		}
		if(input.nextLine().equals("true"))
		{
			model.foundBelt();
		}
		if(input.nextLine().equals("true"))
		{
			model.foundKey();
		}
	}
	public void save()
	{
		fileOut = new File("gameSave.txt");
		PrintWriter output = null;
		try 
		{
			output = new PrintWriter(fileOut);
		} catch (FileNotFoundException e) 
		{
			System.out.println("Could not create file");
		}
		if(model.getCowel())
		{
			output.println("true");
		}
		else
		{
			output.println("false");
		}

		if(model.getChestPiece())
		{
			output.println("true");
		}
		else
		{
			output.println("false");
		}
		if(model.getPants())
		{
			output.println("true");
		}
		else
		{
			output.println("false");
		}
		if(model.getBatarang())
		{
			output.println("true");
		}
		else
		{
			output.println("false");
		}
		if(model.getBelt())
		{
			output.println("true");
		}
		else
		{
			output.println("false");
		}
		if(model.getKey())
		{
			output.println("true");
		}
		else
		{
			output.println("false");
		}
		output.close();
	}
	private void openFile()
	{
		JFileChooser chooser = new JFileChooser();
		
	    int returnVal = chooser.showOpenDialog(null);
	    
	    if(returnVal == JFileChooser.APPROVE_OPTION) 
	    {
	    	file = (chooser.getSelectedFile());
	    }
	    else
	    {
	    	System.out.println("Could not read a file.");
	    }
	}
}
