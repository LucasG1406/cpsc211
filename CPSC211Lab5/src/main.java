import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import javax.swing.JFileChooser;

public class main {

	public static void main(String[] args) 
	{
		main m = new main();
		m.go();

	}
	public void go()
	{
		File file = openFile();
//		for(int i = 0; i < file.list().length; i++)
//		{
//			graphSolve solve = new graphSolve(file.listFiles()[i]);
//		}
		graphSolve solve = new graphSolve(file.listFiles()[0]);
	}
	private File openFile()
	{
		JFileChooser chooser = new JFileChooser();
		chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
	    int returnVal = chooser.showOpenDialog(null);
	    
	    if(returnVal == JFileChooser.APPROVE_OPTION) 
	    {
	    	File file = (chooser.getSelectedFile());
	    	return file;
	    }
	    else
	    {
	    	System.out.println("Could not read a file.");
	    	return null;
	    }
	}

}
