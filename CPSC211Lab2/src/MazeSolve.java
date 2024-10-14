 public class MazeSolve 
{
	private String out = "";
	private MazeSpaces[][] maze = null;
	private MazeSpaces[][] mazeBackup = null;
	public MazeSolve(int height, int width)
	{
		createMaze(height, width);
	}
	public MazeSpaces[][] getMaze()
	{
		return maze;
	}
	public MazeSpaces[][] getMazeBackup()
	{
		return mazeBackup;
	}
	public MazeSpaces getMazeIndex(int i, int j)
	{
		return maze[i][j];
	}
	public void createMaze(int height, int width)
	{
		maze = new MazeSpaces[height][width];
		mazeBackup = new MazeSpaces[height][width];
	}
	public void setMazeWall(int i, int j)
	{
		maze[i][j] = MazeSpaces.Wall;
		mazeBackup[i][j] = MazeSpaces.Wall;
	}
	public void setMazeAvailable(int i, int j)
	{
		maze[i][j] = MazeSpaces.Available;
		mazeBackup[i][j] = MazeSpaces.Available;
	}
	public String solveAlgorithm(int startR, int startC, int endR, int endC)
	{
		String temp = "";
		out += startR + "," + startC + "-";
		if (startR == endR && startC == endC)
		{
			temp = out;
			out = "";
			resetMaze();
			return temp;
		}
		
		if(maze[startR - 1][startC] == MazeSpaces.Available)
		{
			maze[startR][startC] = MazeSpaces.BreadCrumb;
			out = solveAlgorithm(startR - 1, startC, endR, endC);
		}
		else if(maze[startR][startC + 1] == MazeSpaces.Available)
		{
			maze[startR][startC] = MazeSpaces.BreadCrumb;
			out = solveAlgorithm(startR , startC + 1, endR, endC);
		}
		else if(maze[startR + 1][startC] == MazeSpaces.Available)
		{
			maze[startR][startC] = MazeSpaces.BreadCrumb;
			out = solveAlgorithm(startR + 1, startC, endR, endC);
		}
		else if(maze[startR][startC - 1] == MazeSpaces.Available)
		{
			maze[startR][startC] = MazeSpaces.BreadCrumb;
			out = solveAlgorithm(startR, startC - 1, endR, endC);
		}
		else
		{
			if(maze[startR - 1][startC] == MazeSpaces.BreadCrumb)
			{
				maze[startR][startC] = MazeSpaces.Wall;
				out = solveAlgorithm(startR - 1, startC, endR, endC);
			}
			else if(maze[startR][startC + 1] == MazeSpaces.BreadCrumb)
			{
				maze[startR][startC] = MazeSpaces.Wall;
				out = solveAlgorithm(startR , startC + 1, endR, endC);
			}
			else if(maze[startR + 1][startC] == MazeSpaces.BreadCrumb)
			{
				maze[startR][startC] = MazeSpaces.Wall;
				out = solveAlgorithm(startR + 1, startC, endR, endC);
			}
			else if(maze[startR][startC - 1] == MazeSpaces.BreadCrumb)
			{
				maze[startR][startC] = MazeSpaces.Wall;
				out = solveAlgorithm(startR, startC - 1, endR, endC);
			} 
			else 
			{
				resetMaze();
				return "Impossible";
			}
		}
		temp = out;
		out = "";
		resetMaze();
		return temp;
	}
	private void resetMaze()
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
