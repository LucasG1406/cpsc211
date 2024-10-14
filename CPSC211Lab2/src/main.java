import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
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
		File file = getMazeFile();
		Scanner input = null;
		try 
		{
			input = new Scanner(file);
		} catch (FileNotFoundException e) 
		{
			System.out.println("Could not read " + file.getName());
		}
		int width = input.nextInt();
		int height = input.nextInt();
		MazeSolve maze = new MazeSolve(height, width);
		input.nextLine();
		for(int i = 0; i < height; i++)
		{
			String row = input.nextLine();
			for(int j = 0; j < width; j++)
			{
				if(row.charAt(j) == '#')
				{
					maze.setMazeWall(i, j);
				}
				else
				{
					maze.setMazeAvailable(i, j);
				}
			}
		}
		File fileOut = new File(file.getName() + ".out");
		PrintWriter output = null;
		try 
		{
			output = new PrintWriter(fileOut);
		} catch (FileNotFoundException e) 
		{
			System.out.println("Could not create file");
		}
		while(input.hasNextInt())
		{
			int start1 = input.nextInt();
			int start2 = input.nextInt();
			int end1 = input.nextInt();
			int end2 = input.nextInt();
			output.println(maze.solveAlgorithm(start1, start2, end1, end2));
		}
		output.close();
		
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
