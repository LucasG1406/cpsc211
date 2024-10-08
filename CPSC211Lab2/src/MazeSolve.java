import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class MazeSolve 
{
	private File file = null;
	private MazeSpaces[][] maze = null;
	private MazeSpaces[][] mazeBackup = null;
	private String out = "";
	public MazeSolve(File file)
	{
		this.file = file;

	}
	public void createMaze()
	{
		File fileOut = new File("maze.txt.out");
		Scanner input = null;
		try 
		{
			input = new Scanner(file);
		} catch (FileNotFoundException e) 
		{
			System.out.println("Could not read " + file.getName());
		}
		PrintWriter output = null;
		try 
		{
			output = new PrintWriter(fileOut);
		} catch (FileNotFoundException e) 
		{
			System.out.println("Could create file " + file.getName());
		}
		int width = input.nextInt();
		int height = input.nextInt();
		maze = new MazeSpaces[height][width];
		mazeBackup = new MazeSpaces[height][width];
		input.nextLine();
		for(int i = 0; i < height; i++)
		{
			String row = input.nextLine();
			for(int j = 0; j < width; j++)
			{
				if(row.charAt(j) == '#')
				{
					maze[i][j] = MazeSpaces.Wall;
					mazeBackup[i][j] = MazeSpaces.Wall;
				}
				else
				{
					maze[i][j] = MazeSpaces.Available;
					mazeBackup[i][j] = MazeSpaces.Available;
				}
			}
		}
		while(input.hasNextInt())
		{
			int startRow = input.nextInt();
			int startCol = input.nextInt();
			int endRow = input.nextInt();
			int endCol = input.nextInt();
			output.println(solveMaze(startRow, startCol, endRow, endCol));
		}
		output.close();
		input.close();
	}
	private String solveMaze(int startR, int startC, int endR, int endC)
	{
		String temp = "";
		out += startR + "," + startC + "-";
		if (startR == endR && startC == endC)
		{
			temp = out;
			out = "";
			return temp;
		}
		
		if(maze[startR - 1][startC] == MazeSpaces.Available)
		{
			maze[startR][startC] = MazeSpaces.BreadCrumb;
			out = solveMaze(startR - 1, startC, endR, endC);
		}
		else if(maze[startR][startC + 1] == MazeSpaces.Available)
		{
			maze[startR][startC] = MazeSpaces.BreadCrumb;
			out = solveMaze(startR , startC + 1, endR, endC);
		}
		else if(maze[startR + 1][startC] == MazeSpaces.Available)
		{
			maze[startR][startC] = MazeSpaces.BreadCrumb;
			out = solveMaze(startR + 1, startC, endR, endC);
		}
		else if(maze[startR][startC - 1] == MazeSpaces.Available)
		{
			maze[startR][startC] = MazeSpaces.BreadCrumb;
			out = solveMaze(startR, startC - 1, endR, endC);
		}
		else
		{
			if(maze[startR - 1][startC] == MazeSpaces.BreadCrumb)
			{
				maze[startR][startC] = MazeSpaces.Wall;
				out = solveMaze(startR - 1, startC, endR, endC);
			}
			else if(maze[startR][startC + 1] == MazeSpaces.BreadCrumb)
			{
				maze[startR][startC] = MazeSpaces.Wall;
				out = solveMaze(startR , startC + 1, endR, endC);
			}
			else if(maze[startR + 1][startC] == MazeSpaces.BreadCrumb)
			{
				maze[startR][startC] = MazeSpaces.Wall;
				out = solveMaze(startR + 1, startC, endR, endC);
			}
			else if(maze[startR][startC - 1] == MazeSpaces.BreadCrumb)
			{
				maze[startR][startC] = MazeSpaces.Wall;
				out = solveMaze(startR, startC - 1, endR, endC);
			} 
			else 
			{
				return "Impossible";
			}
		}
		setMaze(maze);
		temp = out;
		out = "";
		return temp;
	}
	public void setMaze(MazeSpaces maze[][])
	{
		for(int i = 0; i < maze.length; i++)
		{
			for(int j = 0; j < maze[i].length; j++)
			{
				maze[i][j] = mazeBackup[i][j];
			}
		}
	}

}
