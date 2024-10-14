import static org.junit.Assert.fail;

import java.io.File;

import org.junit.Test;

public class MazeTests {

	@Test
	public void testCreateMaze() 
	{
		MazeSolve maze = new MazeSolve(7, 4);
		if(maze.getMaze() == null)
		{
			fail("Did not properly create the 2d array.");
		}
	}
	@Test
	public void testSetMazeAvailable() 
	{
		MazeSolve maze = new MazeSolve(7, 4);
		maze.setMazeAvailable(0, 0);
		if(maze.getMazeIndex(0, 0) != MazeSpaces.Available)
		{
			fail("Did not properly set the spot to Available.");
		}
	}
	@Test
	public void testSetMazeWall() 
	{
		MazeSolve maze = new MazeSolve(7, 4);
		maze.setMazeWall(0, 0);
		if(maze.getMazeIndex(0, 0) != MazeSpaces.Wall)
		{
			fail("Did not properly set the spot to Wall.");
		}
	}
	@Test
	public void testSolveMaze() 
	{
		MazeSolve maze = new MazeSolve(4, 7);
		String[][] spots = {{"#","#","#","#","#","#","#"},
						    {"#"," ","#"," ","#"," ","#"},
						    {"#"," "," "," ","#"," ","#"},
						    {"#","#","#","#","#","#","#"}};
		for(int i = 0; i < spots.length; i++)
		{
			for(int j = 0; j < spots[i].length; j++)
			{
				if(spots[i][j].equals("#"))
				{
					maze.setMazeWall(i, j);
				}
				else
				{
					maze.setMazeAvailable(i, j);
				}
			}
		}
		if(!(maze.solveAlgorithm(1, 1, 1, 3).equals("1,1-2,1-2,2-2,3-1,3-")))
		{
			fail("Did not correctly Solve the maze");
		}
	}
	@Test
	public void testSolveMazeImpossible() 
	{
		MazeSolve maze = new MazeSolve(4, 7);
		String[][] spots = {{"#","#","#","#","#","#","#"},
						    {"#"," ","#"," ","#"," ","#"},
						    {"#"," "," "," ","#"," ","#"},
						    {"#","#","#","#","#","#","#"}};
		for(int i = 0; i < spots.length; i++)
		{
			for(int j = 0; j < spots[i].length; j++)
			{
				if(spots[i][j].equals("#"))
				{
					maze.setMazeWall(i, j);
				}
				else
				{
					maze.setMazeAvailable(i, j);
				}
			}
		}
		if(!(maze.solveAlgorithm(1, 1, 1, 5).equals("Impossible")))
		{
			fail("Did not correctly Solve the maze");
		}
	}
	
	

}
