
public class LascaBoard 
{
	private StackImplementation<String>[][] board = new StackImplementation[7][7];
	
	public LascaBoard()
	{
		createBoard();
	}
	
	public void createBoard()
	{
		for(int i = 0; i < board.length; i++)
		{
			for(int j = 0; j < board[i].length; j++)
			{
				StackImplementation<String> stack = new StackImplementation<String>();
				board[i][j] = stack;
			}
		}
		placeRedPieces();
		placeBlackPieces();	
	}
	public int getWidth()
    {
        return board[0].length;
    }
    
    public int getHeight()
    {
        return board.length;
    }
    public StackImplementation get(int i, int j)
    {
    	return board[i][j];
    }
    private void placeRedPieces()
    {
    	for(int i = 0; i < 3; i++)
		{
			for(int j = 0; j < board[i].length; j++)
			{
				if(i % 2 == 0)
				{
					if(j % 2 == 0)
					{
						board[i][j].push("R");
					}
				}
				else
				{
					if(j % 2 == 1)
					{
						board[i][j].push("R");
					}
				}
			}
		}
    }
    private void placeBlackPieces()
    {
    	for(int i = 4; i < 7; i++)
		{
			for(int j = 0; j < board[i].length; j++)
			{
				if(i % 2 == 0)
				{
					if(j % 2 == 0)
					{
						board[i][j].push("B");
					}
				}
				else
				{
					if(j % 2 == 1)
					{
						board[i][j].push("B");
					}
				}
			}
		}
    }

}
