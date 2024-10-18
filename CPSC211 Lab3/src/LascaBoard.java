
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
    public String peek(int i, int j)
    {
    	return "Top:" + board[i][j].elements() + ":Bottom";
    }
    public void push(int i, int j, String str)
    {
    	board[i][j].push(str);
    }
    public String checkWinner()
    {
    	int redP = 0;
    	int blackP = 0;
    	for(int i = 0; i < board.length; i++)
		{
			for(int j = 0; j < board[i].length; j++)
			{
				if(board[i][j].top() == ("R"))
				{
					redP++;
				}
				if(board[i][j].top() == ("B"))
				{
					blackP++;
				}
			}
		}
    	if(redP == 0)
    	{
    		return "Red";
    	}
    	else if(blackP == 0)
    	{
    		return "black";
    	}
    	else
    	{
    		return "X";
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

}
