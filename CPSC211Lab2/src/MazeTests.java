import static org.junit.Assert.fail;

import java.io.File;

import org.junit.Test;

public class MazeTests {

	@Test
	public void test() {
		fail("Not yet implemented");
	}
	
	@Test
	public void testResetMazeDiff() 
	{
		File file = new File("blank");
		MazeSolve maze = new MazeSolve(7, 4);
		if(maze.resetMaze() != false)
		{
			fail("Did not check for size");
		}
	}
	@Test
	public void testResetMazeSame() 
	{
		File file = new File("blank");
		MazeSolve maze = new MazeSolve(file);
		MazeSpaces[][] mazes = new MazeSpaces[7][4];
		MazeSpaces[][] mazesBackup = new MazeSpaces[7][4];
		if(maze.resetMaze(mazes, mazesBackup) != false)
		{
			fail("False positive for different size");
		}
	}
	

}
