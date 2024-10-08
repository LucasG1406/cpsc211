import java.io.File;

import javax.swing.JFileChooser;

public class main {

	public static void main(String[] args) 
	{
		main m = new main();
		m.go();

	}
	public void go()
	{
		MazeSolve maze = new MazeSolve(getMazeFile());
		maze.createMaze();
		
	}
	public File getMazeFile()
	{
		JFileChooser chooser = new JFileChooser();
		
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
